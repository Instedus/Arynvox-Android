package Logic.OnBoarding

import Services.IApplicationState
import Services.IState
import androidx.compose.runtime.MutableState
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class OnBoardingModel : IState, ViewModel(), IApplicationState {
    private var _currentState = MutableStateFlow<IOnBoardingState>(IOnBoardingState.Welcome)
        private set

    var currentState = _currentState.asStateFlow()
    override fun GetCurrentState(): MutableState<IState> {
        return _currentState as MutableState<IState>
    }
}