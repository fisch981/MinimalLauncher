package de.fisch981.minimallauncher.data.update

data class AppUpdateRelease(
    val versionName: String,
    val tagName: String,
    val apkUrl: String,
    val apkSizeBytes: Long = 0L,
    val releaseNotes: String = "",
    val publishedAt: String = ""
) {
    fun toJson(): String {
        val sb = StringBuilder(256)
        sb.append('{')
        sb.append("\"versionName\":\"").append(escapeJson(versionName)).append("\",")
        sb.append("\"tagName\":\"").append(escapeJson(tagName)).append("\",")
        sb.append("\"apkUrl\":\"").append(escapeJson(apkUrl)).append("\",")
        sb.append("\"apkSizeBytes\":").append(apkSizeBytes).append(',')
        sb.append("\"releaseNotes\":\"").append(escapeJson(releaseNotes)).append("\",")
        sb.append("\"publishedAt\":\"").append(escapeJson(publishedAt)).append('"')
        sb.append('}')
        return sb.toString()
    }

    companion object {
        fun fromJson(raw: String?): AppUpdateRelease? {
            if (raw.isNullOrBlank()) return null
            val fields = SimpleJsonParser.parseObject(raw) ?: return null
            val versionName = (fields["versionName"] as? String)?.trim().orEmpty()
            val tagName = (fields["tagName"] as? String)?.trim().orEmpty()
            val apkUrl = (fields["apkUrl"] as? String)?.trim().orEmpty()
            if (versionName.isBlank() || apkUrl.isBlank()) return null
            val apkSizeBytes = (fields["apkSizeBytes"] as? Number)?.toLong() ?: 0L
            val releaseNotes = (fields["releaseNotes"] as? String).orEmpty()
            val publishedAt = (fields["publishedAt"] as? String).orEmpty()
            return AppUpdateRelease(
                versionName = versionName,
                tagName = tagName.ifBlank { "v$versionName" },
                apkUrl = apkUrl,
                apkSizeBytes = apkSizeBytes,
                releaseNotes = releaseNotes,
                publishedAt = publishedAt
            )
        }

        private fun escapeJson(value: String): String {
            val sb = StringBuilder(value.length + 8)
            for (ch in value) {
                when (ch) {
                    '\\' -> sb.append("\\\\")
                    '"' -> sb.append("\\\"")
                    '\n' -> sb.append("\\n")
                    '\r' -> sb.append("\\r")
                    '\t' -> sb.append("\\t")
                    else -> if (ch < ' ') {
                        sb.append("\\u").append(ch.code.toString(16).padStart(4, '0'))
                    } else {
                        sb.append(ch)
                    }
                }
            }
            return sb.toString()
        }
    }
}

sealed class UpdateCheckResult {
    data class UpToDate(val etag: String?) : UpdateCheckResult()
    data object NotModified : UpdateCheckResult()
    data class UpdateAvailable(val release: AppUpdateRelease, val etag: String?) : UpdateCheckResult()
    data class Error(val message: String) : UpdateCheckResult()
}

data class AppUpdateUiState(
    val currentVersionName: String,
    val availableRelease: AppUpdateRelease? = null,
    val isChecking: Boolean = false,
    val isDownloading: Boolean = false,
    val downloadProgress: Float? = null,
    val isApkDownloaded: Boolean = false,
    val lastCheckedAtMs: Long = 0L,
    val lastError: String? = null,
    val isDismissedOnHome: Boolean = false
)
