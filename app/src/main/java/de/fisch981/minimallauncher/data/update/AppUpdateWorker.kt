package de.fisch981.minimallauncher.data.update

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import de.fisch981.minimallauncher.BuildConfig
import de.fisch981.minimallauncher.data.repository.FavoritesRepository
import kotlinx.coroutines.flow.first
import java.util.Locale

class AppUpdateWorker(
    appContext: Context,
    params: WorkerParameters
) : CoroutineWorker(appContext, params) {

    override suspend fun doWork(): Result {
        val repo = FavoritesRepository(applicationContext)
        val enabled = repo.autoUpdateCheckFlow.first()
        if (!enabled) return Result.success()

        AppUpdateChecker.cleanupStaleApks(applicationContext, BuildConfig.VERSION_NAME)

        val currentEtag = repo.updateEtagFlow.first()
        val nowMs = System.currentTimeMillis()
        when (val result = AppUpdateChecker.checkLatestRelease(BuildConfig.VERSION_NAME, currentEtag)) {
            is UpdateCheckResult.NotModified -> {
                repo.saveUpdateCheckTimestamp(nowMs)
                val cached = AppUpdateRelease.fromJson(repo.cachedUpdateReleaseJsonFlow.first())
                if (cached != null && AppUpdateChecker.isRemoteNewer(BuildConfig.VERSION_NAME, cached.versionName)) {
                    maybePrefetchAndNotify(repo, cached)
                } else if (cached != null) {
                    repo.clearCachedUpdateRelease()
                }
            }
            is UpdateCheckResult.UpToDate -> {
                repo.saveUpdateCheckMetadata(
                    checkedAtMs = nowMs,
                    etag = result.etag,
                    releaseJson = null
                )
                AppUpdateNotifier.cancelUpdateNotification(applicationContext)
            }
            is UpdateCheckResult.UpdateAvailable -> {
                repo.saveUpdateCheckMetadata(
                    checkedAtMs = nowMs,
                    etag = result.etag,
                    releaseJson = result.release.toJson()
                )
                maybePrefetchAndNotify(repo, result.release)
            }
            is UpdateCheckResult.Error -> {
                return if (runAttemptCount < 2) Result.retry() else Result.success()
            }
        }
        return Result.success()
    }

    private suspend fun maybePrefetchAndNotify(
        repo: FavoritesRepository,
        release: AppUpdateRelease
    ) {
        val autoDownloadWifi = repo.autoDownloadWifiFlow.first()
        var isReadyToInstall = AppUpdateChecker.isApkCached(applicationContext, release)
        if (!isReadyToInstall && autoDownloadWifi && AppUpdateChecker.isUnmeteredWifiConnected(applicationContext)) {
            try {
                AppUpdateChecker.downloadApk(applicationContext, release)
                isReadyToInstall = true
            } catch (_: Exception) {
                isReadyToInstall = false
            }
        }

        val notifyEnabled = repo.updateNotificationsFlow.first()
        val lastNotified = repo.updateNotifiedVersionFlow.first()
        val lastNotifiedAtMs = repo.updateNotifiedAtMsFlow.first()
        val nowMs = System.currentTimeMillis()
        if (notifyEnabled && AppUpdateChecker.shouldNotifyForVersion(
                remoteVersion = release.versionName,
                lastNotifiedVersion = lastNotified,
                lastNotifiedAtMs = lastNotifiedAtMs,
                nowMs = nowMs
            )
        ) {
            val language = repo.appLanguageFlow.first()
            val isGerman = language.isGerman(Locale.getDefault())
            val shown = AppUpdateNotifier.showUpdateAvailableNotification(
                context = applicationContext,
                release = release,
                isReadyToInstall = isReadyToInstall,
                isGerman = isGerman
            )
            if (shown) {
                repo.setUpdateNotifiedVersion(release.versionName, nowMs)
            }
        }
    }
}
