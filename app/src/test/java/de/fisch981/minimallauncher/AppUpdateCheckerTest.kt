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
}
