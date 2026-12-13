package Services

import Logic.OnBoarding.OnBoardingModel
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import dagger.hilt.android.scopes.ActivityScoped


class ApplicationState(initialState: IState) : IApplicationState{
    private var _currentState = mutableStateOf(initialState)

    override fun GetCurrentState(): MutableState<IState> {
        return _currentState
    }

    open fun changeState(state: IState){
        _currentState.value = state
    }
}