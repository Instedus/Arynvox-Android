package Logic.MainPage

import Services.IApplicationState
import Services.IState
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class MainPageModel : IState, ViewModel(), IApplicationState<IMainPageState> {
    private var _currentState = MutableStateFlow<IMainPageState>(IMainPageState.Chats)

    override var currentState = _currentState.asStateFlow()
}