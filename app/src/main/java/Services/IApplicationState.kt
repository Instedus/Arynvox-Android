package Services

import Logic.OnBoarding.IOnBoardingState
import androidx.compose.runtime.MutableState
import kotlinx.coroutines.flow.StateFlow

interface IApplicationState<out T> {
    val currentState : StateFlow<T>
}