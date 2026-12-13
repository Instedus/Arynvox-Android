package Views.Screens.OnBoarding

import Logic.OnBoarding.IOnBoardingState
import Services.IApplicationState
import Services.IState
import Views.IScreenLogic
import Views.ScreenView
import androidx.compose.runtime.Composable
import kotlinx.coroutines.CoroutineScope

class LoadingPage(
    applicationState: IApplicationState<IState>,
    scope: CoroutineScope,
    logic: IScreenLogic
) : ScreenView(applicationState, scope, logic) {
    override fun Matches(state: IState): Boolean {
        return state is IOnBoardingState.Loading
    }

    @Composable
    override fun Display() {
        TODO("Not yet implemented")
    }

    override fun GetScreenPath(): String {
        return "LoadingPage"
    }
}