package Logic.OnBoarding

import Services.IOnBoardingState
import Services.IState
import Views.ScreenView
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class OnBoardingModel : IState, ViewModel() {
    var _currentState = MutableStateFlow<IOnBoardingState>(IOnBoardingState.Welcome)
        private set

    var currentState = _currentState.asStateFlow()

    override fun ChangeView(view: ScreenView): ScreenView {

    }
}