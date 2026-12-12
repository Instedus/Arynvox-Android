package Views.Screens

import Services.ApplicationState
import Views.ScreenLogic
import Views.ScreenView
import androidx.lifecycle.lifecycleScope
import dagger.hilt.android.scopes.ActivityScoped
import kotlinx.coroutines.CoroutineScope
import javax.inject.Inject


@ActivityScoped
class InitializeScreens @Inject constructor(private val screenLogic: ScreenLogic, private val applicationState: ApplicationState) {
    private var initialized = false

    fun Init(
        scope: CoroutineScope
    ) {
        if (initialized) return

        val welcomeScreen = WelcomePage(
            applicationState = applicationState,
            scope = scope,
            logic = screenLogic
        )

        welcomeScreen.StartToObserv()
        initialized = true
    }
}