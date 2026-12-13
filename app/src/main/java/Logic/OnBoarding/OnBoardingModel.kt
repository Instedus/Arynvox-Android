package Logic.OnBoarding

import Services.IApplicationState
import Services.IState
import androidx.compose.runtime.MutableState
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

class OnBoardingModel : IState, ViewModel(), IApplicationState<IOnBoardingState> {

    @Inject

    private var _currentState = MutableStateFlow<IOnBoardingState>(IOnBoardingState.Welcome)
        private set

    override var currentState = _currentState.asStateFlow()
}