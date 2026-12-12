package de.fisch981.minimallauncher

import android.app.Application
import de.fisch981.minimallauncher.data.repository.FavoritesRepository
import de.fisch981.minimallauncher.data.update.AppUpdateChecker
import de.fisch981.minimallauncher.data.update.AppUpdateScheduler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class MinimalLauncherApp : Application() {

    private val appScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    override fun onCreate() {
        super.onCreate()
        appScope.launch {
            AppUpdateChecker.cleanupStaleApks(this@MinimalLauncherApp, BuildConfig.VERSION_NAME)
            val autoUpdateEnabled = FavoritesRepository(this@MinimalLauncherApp).autoUpdateCheckFlow.first()
            AppUpdateScheduler.sync(this@MinimalLauncherApp, autoUpdateEnabled)
        }
    }
}
