package Logic.MainPage

import Services.IState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class MainPageModel : IState, ViewModel() {
    private var _currentState = MutableStateFlow<IMainPageState>(IMainPageState.Chats)

    var currentState = _currentState.asStateFlow()
}