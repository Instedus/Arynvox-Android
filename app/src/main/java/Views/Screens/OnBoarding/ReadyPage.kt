package Views.Screens.OnBoarding

import Logic.OnBoarding.IOnBoardingState
import Services.IApplicationState
import Services.IState
import Views.IScreenLogic
import Views.ScreenView
import androidx.compose.runtime.Composable
import kotlinx.coroutines.CoroutineScope

class ReadyPage(
    applicationState: IApplicationState<IState>,
    scope: CoroutineScope,
    logic: IScreenLogic
) : ScreenView(applicationState, scope, logic) {
    override fun Matches(state: IState): Boolean {
        return state is IOnBoardingState.Ready
    }

    @Composable
    override fun Display() {

    }

    override fun GetScreenPath(): String {
        return "ReadyPage"
    }
}