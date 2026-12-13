package Services

import androidx.compose.runtime.MutableState

interface IApplicationState {
    open fun GetCurrentState() : MutableState<IState>
}