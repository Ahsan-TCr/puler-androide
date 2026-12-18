package com.app.puler

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.app.puler.ui.navigation.AppNavigation
import com.app.puler.ui.theme.AppTheme
import com.app.puler.updater.AppUpdateManager
import com.app.puler.updater.AutoUpdateDialog
import com.app.puler.utils.CrashHandler
import com.app.puler.utils.ThemeManager

class MainActivity : ComponentActivity() {

    private val enableUpdater: Boolean = "true".trim().equals("true", ignoreCase = true)

    override fun onCreate(savedInstanceState: Bundle?) {
        CrashHandler.install(this)
        ThemeManager.init(this)
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        if (enableUpdater) {
            AppUpdateManager.checkForUpdatesOnLaunch(this)
        }

        setContent {
            AppTheme {
                val updateState by AppUpdateManager.state.collectAsState()

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation()

                    if (enableUpdater && updateState.shouldShowAutoUpdateDialog) {
                        AutoUpdateDialog(
                            state = updateState,
                            onDismiss = { AppUpdateManager.dismissAutoUpdateDialog() }
                        )
                    }
                }
            }
        }
    }
}
