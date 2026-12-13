package Logic.MainPage

import Services.IState

sealed interface IMainPageState {
    data object Chats : IMainPageState, IState
    data object Settings : IMainPageState, IState
    data object Contacts : IMainPageState, IState
    data class Error(val mes : String) : IMainPageState, IState

}