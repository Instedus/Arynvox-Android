package Logic.OnBoarding

import Services.ApplicationState
import Views.Screens.EntryPage
import Views.Screens.MainPage
import Views.Screens.OnBoarding.LoadingPage
import Views.Screens.OnBoarding.ReadyPage
import Views.Screens.OnBoarding.WelcomePage
import dagger.hilt.android.scopes.ActivityScoped
import kotlinx.coroutines.CoroutineScope
import javax.inject.Inject

@ActivityScoped
class InitializeOnBoardingScreens @Inject constructor(private val mainAppScreensLogic: ScreenLogicOnBoardingModel, private val applicationState: OnBoardingModel) {
    private var initialized = false

    fun Init(
        scope: CoroutineScope
    ) {
        if (initialized) return

        val loadingPage : LoadingPage = LoadingPage(
            applicationState = applicationState,
            scope = scope,
            logic = mainAppScreensLogic
        )

        loadingPage.StartToObserv()

        val readyPage : ReadyPage = ReadyPage(
            applicationState = applicationState,
            scope = scope,
            logic = mainAppScreensLogic
        )

        readyPage.StartToObserv()

        val welcomePage : WelcomePage = WelcomePage(
            applicationState = applicationState,
            scope = scope,
            logic = mainAppScreensLogic
        )

        welcomePage.StartToObserv()

        initialized = true
    }
}