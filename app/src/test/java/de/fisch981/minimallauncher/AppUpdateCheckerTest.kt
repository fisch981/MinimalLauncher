package de.fisch981.minimallauncher

import de.fisch981.minimallauncher.data.update.AppUpdateChecker
import de.fisch981.minimallauncher.data.update.AppUpdateRelease
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class AppUpdateCheckerTest {

    @Test
    fun isRemoteNewer_handlesSemVerProperly() {
        assertTrue(AppUpdateChecker.isRemoteNewer("1.2.4", "v1.3.0"))
        assertTrue(AppUpdateChecker.isRemoteNewer("1.2.9", "v1.2.10"))
        assertTrue(AppUpdateChecker.isRemoteNewer("1.9.9", "2.0.0"))

        assertFalse(AppUpdateChecker.isRemoteNewer("1.3.0", "v1.3.0"))
        assertFalse(AppUpdateChecker.isRemoteNewer("1.3.0", "1.2.9"))
        assertFalse(AppUpdateChecker.isRemoteNewer("1.3.0", "invalid"))
    }

    @Test
    fun isTrustedDownloadUrl_allowsOnlyGithubHttpsUrls() {
        assertTrue(
            AppUpdateChecker.isTrustedDownloadUrl(
                "https://github.com/fisch981/MinimalLauncher/releases/download/v1.3.0/MinimalLauncher-release.apk"
            )
        )
        assertTrue(
            AppUpdateChecker.isTrustedDownloadUrl(
                "https://objects.githubusercontent.com/github-production-release-asset/123/MinimalLauncher-release.apk"
            )
        )
        assertFalse(
            AppUpdateChecker.isTrustedDownloadUrl(
                "http://github.com/fisch981/MinimalLauncher/releases/download/v1.3.0/MinimalLauncher-release.apk"
            )
        )
        assertFalse(
            AppUpdateChecker.isTrustedDownloadUrl(
                "https://evil.example.com/MinimalLauncher-release.apk"
            )
        )
    }

    @Test
    fun parseLatestReleaseJson_extractsStableReleaseAndPreferredApk() {
        val json = """
            {
              "tag_name": "v1.3.1",
              "draft": false,
              "prerelease": false,
              "published_at": "2026-12-13T10:00:00Z",
              "body": "Bugfixes und Feinschliff\n- Punkt 1",
              "assets": [
                {
                  "name": "notes.txt",
                  "size": 120,
                  "browser_download_url": "https://github.com/fisch981/MinimalLauncher/releases/download/v1.3.1/notes.txt"
                },
                {
                  "name": "MinimalLauncher-release.apk",
                  "size": 1654321,
                  "browser_download_url": "https://github.com/fisch981/MinimalLauncher/releases/download/v1.3.1/MinimalLauncher-release.apk"
                }
              ]
            }
        """.trimIndent()

        val parsed = AppUpdateChecker.parseLatestReleaseJson(json)
        assertNotNull(parsed)
        assertEquals("1.3.1", parsed!!.versionName)
        assertEquals("v1.3.1", parsed.tagName)
        assertEquals(1654321L, parsed.apkSizeBytes)
        assertEquals("Bugfixes und Feinschliff\n- Punkt 1", parsed.releaseNotes)
        assertEquals(
            "https://github.com/fisch981/MinimalLauncher/releases/download/v1.3.1/MinimalLauncher-release.apk",
            parsed.apkUrl
        )
    }

    @Test
    fun parseLatestReleaseJson_ignoresDraftPrereleaseAndUntrustedUrls() {
        val prereleaseJson = """
            {
              "tag_name": "v1.4.0",
              "draft": false,
              "prerelease": true,
              "assets": [
                {
                  "name": "MinimalLauncher-release.apk",
                  "size": 1000,
                  "browser_download_url": "https://github.com/fisch981/MinimalLauncher/releases/download/v1.4.0/MinimalLauncher-release.apk"
                }
              ]
            }
        """.trimIndent()
        assertNull(AppUpdateChecker.parseLatestReleaseJson(prereleaseJson))

        val untrustedJson = """
            {
              "tag_name": "v1.4.0",
              "draft": false,
              "prerelease": false,
              "assets": [
                {
                  "name": "MinimalLauncher-release.apk",
                  "size": 1000,
                  "browser_download_url": "https://example.org/MinimalLauncher-release.apk"
                }
              ]
            }
        """.trimIndent()
        assertNull(AppUpdateChecker.parseLatestReleaseJson(untrustedJson))
    }

    @Test
    fun releaseModel_jsonRoundTripPreservesFields() {
        val release = AppUpdateRelease(
            versionName = "1.3.1",
            tagName = "v1.3.1",
            apkUrl = "https://github.com/fisch981/MinimalLauncher/releases/download/v1.3.1/MinimalLauncher-release.apk",
            apkSizeBytes = 1550000L,
            releaseNotes = "Line 1\nLine \"2\"",
            publishedAt = "2026-12-13T10:00:00Z"
        )
        val restored = AppUpdateRelease.fromJson(release.toJson())
        assertEquals(release, restored)
    }

    @Test
    fun shouldNotifyForVersion_respects72HourReminderInterval() {
        val t0 = 1_700_000_000_000L
        val interval = AppUpdateChecker.UPDATE_REMINDER_INTERVAL_MS

        assertTrue(AppUpdateChecker.shouldNotifyForVersion("1.5.5", null, 0L, t0))
        assertTrue(AppUpdateChecker.shouldNotifyForVersion("1.5.5", "1.5.4", t0 - 1_000L, t0))
        assertTrue(AppUpdateChecker.shouldNotifyForVersion("1.5.5", "1.5.5", 0L, t0))
        assertFalse(AppUpdateChecker.shouldNotifyForVersion("1.5.5", "1.5.5", t0, t0 + interval - 1L))
        assertTrue(AppUpdateChecker.shouldNotifyForVersion("1.5.5", "1.5.5", t0, t0 + interval))
        assertTrue(AppUpdateChecker.shouldNotifyForVersion("1.5.5", "1.5.5", t0, t0 + interval + 60_000L))
    }

    @Test
    fun isHomeHintDismissed_expiresAfter72Hours() {
        val t0 = 1_700_000_000_000L
        val interval = AppUpdateChecker.UPDATE_REMINDER_INTERVAL_MS

        assertFalse(AppUpdateChecker.isHomeHintDismissed("1.5.5", null, 0L, t0))
        assertFalse(AppUpdateChecker.isHomeHintDismissed("1.5.5", "1.5.4", t0, t0 + 1_000L))
        assertFalse(AppUpdateChecker.isHomeHintDismissed("1.5.5", "1.5.5", 0L, t0))
        assertTrue(AppUpdateChecker.isHomeHintDismissed("1.5.5", "1.5.5", t0, t0 + interval - 1L))
        assertFalse(AppUpdateChecker.isHomeHintDismissed("1.5.5", "1.5.5", t0, t0 + interval))
        assertFalse(AppUpdateChecker.isHomeHintDismissed("1.5.5", "1.5.5", t0, t0 + interval + 60_000L))
    }

    @Test
    fun parseReleasesJson_combinesAllNewerReleaseNotesAndExcludesCurrentOrOlder() {
        val json = """
            [
              {
                "tag_name": "v1.5.7",
                "draft": false,
                "prerelease": false,
                "published_at": "2026-12-19T10:00:00Z",
                "body": "- Feature C",
                "assets": [
                  {
                    "name": "MinimalLauncher-release.apk",
                    "size": 1700000,
                    "browser_download_url": "https://github.com/fisch981/MinimalLauncher/releases/download/v1.5.7/MinimalLauncher-release.apk"
                  }
                ]
              },
              {
                "tag_name": "v1.5.6",
                "draft": false,
                "prerelease": true,
                "body": "- Should be ignored",
                "assets": []
              },
              {
                "tag_name": "v1.5.5",
                "draft": false,
                "prerelease": false,
                "published_at": "2026-12-17T10:00:00Z",
                "body": "- Feature B",
                "assets": [
                  {
                    "name": "MinimalLauncher-release.apk",
                    "size": 1650000,
                    "browser_download_url": "https://github.com/fisch981/MinimalLauncher/releases/download/v1.5.5/MinimalLauncher-release.apk"
                  }
                ]
              },
              {
                "tag_name": "v1.5.4",
                "draft": false,
                "prerelease": false,
                "published_at": "2026-12-15T10:00:00Z",
                "body": "- Current version note",
                "assets": [
                  {
                    "name": "MinimalLauncher-release.apk",
                    "size": 1600000,
                    "browser_download_url": "https://github.com/fisch981/MinimalLauncher/releases/download/v1.5.4/MinimalLauncher-release.apk"
                  }
                ]
              }
            ]
        """.trimIndent()

        val parsed = AppUpdateChecker.parseReleasesJson(json, currentVersion = "1.5.4")
        assertNotNull(parsed)
        assertEquals("1.5.7", parsed!!.versionName)
        assertEquals("v1.5.7\n- Feature C\n\nv1.5.5\n- Feature B", parsed.releaseNotes)

        val singleStep = AppUpdateChecker.parseReleasesJson(json, currentVersion = "1.5.5")
        assertNotNull(singleStep)
        assertEquals("1.5.7", singleStep!!.versionName)
        assertEquals("- Feature C", singleStep.releaseNotes)

        val upToDate = AppUpdateChecker.parseReleasesJson(json, currentVersion = "1.5.7")
        assertNull(upToDate)
    }
}
