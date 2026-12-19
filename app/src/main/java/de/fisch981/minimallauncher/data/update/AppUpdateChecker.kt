package de.fisch981.minimallauncher.data.update

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import java.io.File
import java.io.FileOutputStream
import java.net.HttpURLConnection
import java.net.URI
import java.net.URL

object AppUpdateChecker {

    const val LATEST_RELEASE_URL =
        "https://api.github.com/repos/fisch981/MinimalLauncher/releases/latest"
    const val RELEASES_LIST_URL =
        "https://api.github.com/repos/fisch981/MinimalLauncher/releases?per_page=50"
    const val PREFERRED_APK_NAME = "MinimalLauncher-release.apk"
    const val AUTO_CHECK_INTERVAL_MS = 24L * 60L * 60L * 1000L
    const val FOREGROUND_ERROR_COOLDOWN_MS = 60L * 60L * 1000L
    const val UPDATE_REMINDER_INTERVAL_MS = 72L * 60L * 60L * 1000L
    private const val UPDATES_SUBDIR = "updates"
    private const val CONNECT_TIMEOUT_MS = 10_000
    private const val READ_TIMEOUT_MS = 15_000
    private const val DOWNLOAD_READ_TIMEOUT_MS = 60_000

    fun normalizeVersion(raw: String): String {
        val trimmed = raw.trim().removePrefix("v").removePrefix("V")
        return trimmed.substringBefore('-').substringBefore('+').trim()
    }

    fun parseSemVer(raw: String): Triple<Int, Int, Int>? {
        val normalized = normalizeVersion(raw)
        if (normalized.isEmpty()) return null
        val parts = normalized.split('.')
        if (parts.isEmpty() || parts.size > 3) return null
        val major = parts[0].toIntOrNull() ?: return null
        val minor = if (parts.size >= 2) parts[1].toIntOrNull() ?: return null else 0
        val patch = if (parts.size >= 3) parts[2].toIntOrNull() ?: return null else 0
        if (major < 0 || minor < 0 || patch < 0) return null
        return Triple(major, minor, patch)
    }

    fun compareVersions(first: String, second: String): Int? {
        val a = parseSemVer(first) ?: return null
        val b = parseSemVer(second) ?: return null
        if (a.first != b.first) return a.first.compareTo(b.first)
        if (a.second != b.second) return a.second.compareTo(b.second)
        return a.third.compareTo(b.third)
    }

    fun isRemoteNewer(currentVersion: String, remoteVersion: String): Boolean {
        val cmp = compareVersions(remoteVersion, currentVersion) ?: return false
        return cmp > 0
    }

    fun shouldNotifyForVersion(
        remoteVersion: String,
        lastNotifiedVersion: String?,
        lastNotifiedAtMs: Long,
        nowMs: Long
    ): Boolean {
        if (lastNotifiedVersion != remoteVersion) return true
        if (lastNotifiedAtMs <= 0L) return true
        return nowMs - lastNotifiedAtMs >= UPDATE_REMINDER_INTERVAL_MS
    }

    fun isHomeHintDismissed(
        remoteVersion: String,
        dismissedVersion: String?,
        dismissedAtMs: Long,
        nowMs: Long
    ): Boolean {
        if (dismissedVersion != remoteVersion) return false
        if (dismissedAtMs <= 0L) return false
        return nowMs - dismissedAtMs < UPDATE_REMINDER_INTERVAL_MS
    }

    fun isTrustedDownloadUrl(url: String): Boolean {
        return try {
            val uri = URI(url.trim())
            if (!uri.scheme.equals("https", ignoreCase = true)) return false
            val host = uri.host?.lowercase() ?: return false
            host == "github.com" ||
                host == "objects.githubusercontent.com" ||
                host == "release-assets.githubusercontent.com" ||
                host == "github-releases.githubusercontent.com" ||
                host.endsWith(".githubusercontent.com")
        } catch (_: Exception) {
            false
        }
    }

    fun parseLatestReleaseJson(json: String): AppUpdateRelease? {
        val root = SimpleJsonParser.parseObject(json) ?: return null
        val isDraft = root["draft"] as? Boolean ?: false
        val isPrerelease = root["prerelease"] as? Boolean ?: false
        if (isDraft || isPrerelease) return null

        val tagName = (root["tag_name"] as? String)?.trim().orEmpty()
        val normalizedVersion = normalizeVersion(tagName)
        if (parseSemVer(normalizedVersion) == null) return null

        val assets = (root["assets"] as? List<*>)?.mapNotNull { it as? Map<*, *> } ?: emptyList()
        val preferredAsset = assets.firstOrNull { asset ->
            (asset["name"] as? String).equals(PREFERRED_APK_NAME, ignoreCase = true)
        } ?: assets.firstOrNull { asset ->
            (asset["name"] as? String)?.endsWith(".apk", ignoreCase = true) == true
        } ?: return null

        val apkUrl = (preferredAsset["browser_download_url"] as? String)?.trim().orEmpty()
        if (!isTrustedDownloadUrl(apkUrl)) return null

        val apkSize = (preferredAsset["size"] as? Number)?.toLong() ?: 0L
        val releaseNotes = (root["body"] as? String)?.trim().orEmpty()
        val publishedAt = (root["published_at"] as? String)?.trim().orEmpty()

        return AppUpdateRelease(
            versionName = normalizedVersion,
            tagName = tagName,
            apkUrl = apkUrl,
            apkSizeBytes = apkSize,
            releaseNotes = releaseNotes,
            publishedAt = publishedAt
        )
    }

    fun parseReleasesJson(json: String, currentVersion: String): AppUpdateRelease? {
        val rawList = SimpleJsonParser.parseArray(json) ?: return null
        val parsedReleases = mutableListOf<AppUpdateRelease>()
        val allNoteEntries = mutableListOf<Pair<String, String>>()

        for (item in rawList) {
            val map = item as? Map<*, *> ?: continue
            val isDraft = map["draft"] as? Boolean ?: false
            val isPrerelease = map["prerelease"] as? Boolean ?: false
            if (isDraft || isPrerelease) continue

            val tagName = (map["tag_name"] as? String)?.trim().orEmpty()
            val normalizedVersion = normalizeVersion(tagName)
            if (parseSemVer(normalizedVersion) == null) continue

            val releaseNotes = (map["body"] as? String)?.trim().orEmpty()
            if (releaseNotes.isNotBlank()) {
                allNoteEntries.add(normalizedVersion to releaseNotes)
            }

            val assets = (map["assets"] as? List<*>)?.mapNotNull { it as? Map<*, *> } ?: emptyList()
            val preferredAsset = assets.firstOrNull { asset ->
                (asset["name"] as? String).equals(PREFERRED_APK_NAME, ignoreCase = true)
            } ?: assets.firstOrNull { asset ->
                (asset["name"] as? String)?.endsWith(".apk", ignoreCase = true) == true
            } ?: continue

            val apkUrl = (preferredAsset["browser_download_url"] as? String)?.trim().orEmpty()
            if (!isTrustedDownloadUrl(apkUrl)) continue

            val apkSize = (preferredAsset["size"] as? Number)?.toLong() ?: 0L
            val publishedAt = (map["published_at"] as? String)?.trim().orEmpty()

            parsedReleases.add(
                AppUpdateRelease(
                    versionName = normalizedVersion,
                    tagName = tagName,
                    apkUrl = apkUrl,
                    apkSizeBytes = apkSize,
                    releaseNotes = releaseNotes,
                    publishedAt = publishedAt
                )
            )
        }

        val latest = parsedReleases
            .filter { isRemoteNewer(currentVersion, it.versionName) }
            .maxWithOrNull { a, b -> compareVersions(a.versionName, b.versionName) ?: 0 }
            ?: return null

        val relevantNotes = allNoteEntries
            .filter { (version, _) ->
                val newerThanCurrent = compareVersions(version, currentVersion)?.let { it > 0 } == true
                val upToLatest = compareVersions(version, latest.versionName)?.let { it <= 0 } == true
                newerThanCurrent && upToLatest
            }
            .distinctBy { it.first }
            .sortedWith { a, b -> compareVersions(b.first, a.first) ?: 0 }

        val combinedNotes = when (relevantNotes.size) {
            0 -> latest.releaseNotes
            1 -> relevantNotes.first().second
            else -> relevantNotes.joinToString("\n\n") { (version, notes) ->
                "v$version\n$notes"
            }
        }

        return latest.copy(releaseNotes = combinedNotes)
    }

    fun checkLatestRelease(currentVersion: String, etag: String?): UpdateCheckResult {
        var connection: HttpURLConnection? = null
        return try {
            connection = (URL(RELEASES_LIST_URL).openConnection() as HttpURLConnection).apply {
                requestMethod = "GET"
                connectTimeout = CONNECT_TIMEOUT_MS
                readTimeout = READ_TIMEOUT_MS
                setRequestProperty("Accept", "application/vnd.github+json")
                setRequestProperty("User-Agent", "MinimalLauncher/$currentVersion")
                if (!etag.isNullOrBlank()) {
                    setRequestProperty("If-None-Match", etag)
                }
            }

            val responseCode = connection.responseCode
            val responseEtag = connection.getHeaderField("ETag")?.takeIf { it.isNotBlank() } ?: etag
            when (responseCode) {
                HttpURLConnection.HTTP_NOT_MODIFIED -> UpdateCheckResult.NotModified
                HttpURLConnection.HTTP_OK -> {
                    val body = connection.inputStream.bufferedReader(Charsets.UTF_8).use { it.readText() }
                    val release = parseReleasesJson(body, currentVersion)
                        ?: return UpdateCheckResult.UpToDate(responseEtag)
                    UpdateCheckResult.UpdateAvailable(release = release, etag = responseEtag)
                }
                else -> UpdateCheckResult.Error("HTTP $responseCode")
            }
        } catch (e: Exception) {
            UpdateCheckResult.Error(e.localizedMessage ?: e.javaClass.simpleName)
        } finally {
            connection?.disconnect()
        }
    }

    fun getUpdatesDir(context: Context): File {
        val dir = File(context.cacheDir, UPDATES_SUBDIR)
        if (!dir.exists()) {
            dir.mkdirs()
        }
        return dir
    }

    fun getApkFile(context: Context, versionName: String): File {
        val safeVersion = normalizeVersion(versionName).replace(Regex("[^0-9A-Za-z._-]"), "_")
        return File(getUpdatesDir(context), "MinimalLauncher-$safeVersion.apk")
    }

    fun isApkCached(context: Context, release: AppUpdateRelease): Boolean {
        val file = getApkFile(context, release.versionName)
        if (!file.isFile) return false
        val len = file.length()
        if (len <= 0L) return false
        return release.apkSizeBytes <= 0L || len == release.apkSizeBytes
    }

    fun downloadApk(
        context: Context,
        release: AppUpdateRelease,
        onProgress: (Float?) -> Unit = {}
    ): File {
        require(isTrustedDownloadUrl(release.apkUrl)) { "Untrusted APK download URL" }
        val targetFile = getApkFile(context, release.versionName)
        if (isApkCached(context, release)) {
            onProgress(1f)
            return targetFile
        }

        val updatesDir = getUpdatesDir(context)
        val tempFile = File(updatesDir, "${targetFile.name}.tmp")
        if (tempFile.exists()) {
            tempFile.delete()
        }

        var currentUrl = release.apkUrl
        var redirects = 0
        var connection: HttpURLConnection? = null
        try {
            while (true) {
                require(isTrustedDownloadUrl(currentUrl)) { "Untrusted redirect URL" }
                val conn = (URL(currentUrl).openConnection() as HttpURLConnection).apply {
                    requestMethod = "GET"
                    instanceFollowRedirects = false
                    connectTimeout = CONNECT_TIMEOUT_MS
                    readTimeout = DOWNLOAD_READ_TIMEOUT_MS
                    setRequestProperty("User-Agent", "MinimalLauncher/${release.versionName}")
                }
                connection = conn
                val code = conn.responseCode
                if (code in listOf(
                        HttpURLConnection.HTTP_MOVED_PERM,
                        HttpURLConnection.HTTP_MOVED_TEMP,
                        HttpURLConnection.HTTP_SEE_OTHER,
                        307,
                        308
                    )
                ) {
                    val location = conn.getHeaderField("Location") ?: error("Missing redirect location")
                    conn.disconnect()
                    redirects++
                    require(redirects <= 5) { "Too many redirects" }
                    currentUrl = URL(URL(currentUrl), location).toString()
                    continue
                }
                if (code != HttpURLConnection.HTTP_OK) {
                    error("HTTP $code")
                }
                break
            }

            val activeConn = connection!!
            val expectedBytes = activeConn.contentLengthLong.takeIf { it > 0L } ?: release.apkSizeBytes
            var downloadedBytes = 0L
            val buffer = ByteArray(16 * 1024)

            activeConn.inputStream.use { input ->
                FileOutputStream(tempFile).use { output ->
                    while (true) {
                        val read = input.read(buffer)
                        if (read == -1) break
                        output.write(buffer, 0, read)
                        downloadedBytes += read
                        if (expectedBytes > 0L) {
                            onProgress((downloadedBytes.toFloat() / expectedBytes.toFloat()).coerceIn(0f, 1f))
                        } else {
                            onProgress(null)
                        }
                    }
                    output.flush()
                }
            }

            if (downloadedBytes <= 0L) {
                error("Empty APK download")
            }
            if (release.apkSizeBytes > 0L && tempFile.length() != release.apkSizeBytes) {
                error("Incomplete APK download")
            }

            if (targetFile.exists()) {
                targetFile.delete()
            }
            if (!tempFile.renameTo(targetFile)) {
                tempFile.copyTo(targetFile, overwrite = true)
                tempFile.delete()
            }

            updatesDir.listFiles()?.forEach { child ->
                if (child.absolutePath != targetFile.absolutePath) {
                    child.delete()
                }
            }

            onProgress(1f)
            return targetFile
        } catch (e: Exception) {
            tempFile.delete()
            throw e
        } finally {
            connection?.disconnect()
        }
    }

    fun cleanupStaleApks(context: Context, currentVersion: String) {
        val dir = File(context.cacheDir, UPDATES_SUBDIR)
        if (!dir.isDirectory) return
        val files = dir.listFiles() ?: return
        for (file in files) {
            val name = file.name
            if (name.endsWith(".tmp")) {
                file.delete()
                continue
            }
            if (name.startsWith("MinimalLauncher-") && name.endsWith(".apk")) {
                val fileVersion = name.removePrefix("MinimalLauncher-").removeSuffix(".apk")
                val cmp = compareVersions(fileVersion, currentVersion)
                if (cmp == null || cmp <= 0) {
                    file.delete()
                }
            }
        }
    }

    fun isNetworkConnected(context: Context): Boolean {
        val cm = context.getSystemService(Context.CONNECTIVITY_SERVICE) as? ConnectivityManager ?: return false
        val network = cm.activeNetwork ?: return false
        val caps = cm.getNetworkCapabilities(network) ?: return false
        return caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
    }

    fun isUnmeteredWifiConnected(context: Context): Boolean {
        val cm = context.getSystemService(Context.CONNECTIVITY_SERVICE) as? ConnectivityManager ?: return false
        val network = cm.activeNetwork ?: return false
        val caps = cm.getNetworkCapabilities(network) ?: return false
        return caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET) &&
            caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_NOT_METERED)
    }
}

internal object SimpleJsonParser {

    fun parseObject(raw: String): Map<String, Any?>? {
        val parser = Parser(raw)
        val value = parser.parseValue()
        return value as? Map<String, Any?>
    }

    fun parseArray(raw: String): List<Any?>? {
        val parser = Parser(raw)
        val value = parser.parseValue()
        return value as? List<Any?>
    }

    private class Parser(private val input: String) {
        private var index = 0

        fun parseValue(): Any? {
            skipWhitespace()
            if (index >= input.length) return null
            return when (input[index]) {
                '{' -> parseObject()
                '[' -> parseArray()
                '"' -> parseString()
                't', 'f' -> parseBoolean()
                'n' -> parseNull()
                else -> parseNumber()
            }
        }

        private fun parseObject(): Map<String, Any?>? {
            if (input[index] != '{') return null
            index++
            val result = LinkedHashMap<String, Any?>()
            skipWhitespace()
            if (index < input.length && input[index] == '}') {
                index++
                return result
            }
            while (index < input.length) {
                skipWhitespace()
                if (index >= input.length || input[index] != '"') return null
                val key = parseString() ?: return null
                skipWhitespace()
                if (index >= input.length || input[index] != ':') return null
                index++
                val value = parseValue()
                result[key] = value
                skipWhitespace()
                if (index >= input.length) return null
                when (input[index]) {
                    ',' -> index++
                    '}' -> {
                        index++
                        return result
                    }
                    else -> return null
                }
            }
            return null
        }

        private fun parseArray(): List<Any?>? {
            if (input[index] != '[') return null
            index++
            val result = mutableListOf<Any?>()
            skipWhitespace()
            if (index < input.length && input[index] == ']') {
                index++
                return result
            }
            while (index < input.length) {
                result.add(parseValue())
                skipWhitespace()
                if (index >= input.length) return null
                when (input[index]) {
                    ',' -> index++
                    ']' -> {
                        index++
                        return result
                    }
                    else -> return null
                }
            }
            return null
        }

        private fun parseString(): String? {
            if (input[index] != '"') return null
            index++
            val sb = StringBuilder()
            while (index < input.length) {
                val ch = input[index++]
                when (ch) {
                    '"' -> return sb.toString()
                    '\\' -> {
                        if (index >= input.length) return null
                        when (val esc = input[index++]) {
                            '"', '\\', '/' -> sb.append(esc)
                            'b' -> sb.append('\b')
                            'f' -> sb.append('\u000C')
                            'n' -> sb.append('\n')
                            'r' -> sb.append('\r')
                            't' -> sb.append('\t')
                            'u' -> {
                                if (index + 4 > input.length) return null
                                val hex = input.substring(index, index + 4)
                                index += 4
                                val code = hex.toIntOrNull(16) ?: return null
                                sb.append(code.toChar())
                            }
                            else -> sb.append(esc)
                        }
                    }
                    else -> sb.append(ch)
                }
            }
            return null
        }

        private fun parseBoolean(): Boolean? {
            return if (input.startsWith("true", index)) {
                index += 4
                true
            } else if (input.startsWith("false", index)) {
                index += 5
                false
            } else {
                null
            }
        }

        private fun parseNull(): Any? {
            if (input.startsWith("null", index)) {
                index += 4
            }
            return null
        }

        private fun parseNumber(): Number? {
            val start = index
            if (index < input.length && input[index] == '-') index++
            while (index < input.length && (input[index].isDigit() || input[index] in ".eE+-")) {
                index++
            }
            val token = input.substring(start, index)
            return token.toLongOrNull() ?: token.toDoubleOrNull()
        }

        private fun skipWhitespace() {
            while (index < input.length && input[index].isWhitespace()) {
                index++
            }
        }
    }
}
