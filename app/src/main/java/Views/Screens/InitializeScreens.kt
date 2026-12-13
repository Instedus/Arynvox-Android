package Views.Screens

import Services.ApplicationState
import Views.MainAppScreensLogic
import dagger.hilt.android.scopes.ActivityScoped
import kotlinx.coroutines.CoroutineScope
import javax.inject.Inject


@ActivityScoped
class InitializeScreens @Inject constructor(private val mainAppScreensLogic: MainAppScreensLogic, private val applicationState: ApplicationState) {
    private var initialized = false

    fun Init(
        scope: CoroutineScope
    ) {
        if (initialized) return

        val welcomeScreen = EntryPage(
            applicationState = applicationState,
            scope = scope,
            logic = mainAppScreensLogic
        )

        welcomeScreen.StartToObserv()

        val mainScreen = MainPage(
            applicationState = applicationState,
            scope = scope,
            logic = mainAppScreensLogic
        )

        mainScreen.StartToObserv()

        initialized = true
    }
}