package Services

import Logic.OnBoarding.IOnBoardingState
import androidx.compose.runtime.MutableState
import kotlinx.coroutines.flow.StateFlow

interface IApplicationState<out T : IState> {
    val currentState : StateFlow<T>
}