package Services

import Logic.OnBoarding.OnBoardingModel
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import dagger.hilt.android.scopes.ActivityScoped
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow


class ApplicationState(initialState: IState) : IApplicationState<IState>{
    private var _currentState = MutableStateFlow(initialState)

    override val currentState = _currentState.asStateFlow()

    open fun changeState(state: IState){
        _currentState.value = state
    }
}