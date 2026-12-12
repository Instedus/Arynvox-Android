package Services

import Logic.OnBoarding.OnBoardingModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import dagger.hilt.android.scopes.ActivityScoped

@ActivityScoped
class ApplicationState(initialState: IState){
    var _currentState by mutableStateOf(initialState)
        private set

    open fun changeState(state: IState){
        _currentState = state
    }
}