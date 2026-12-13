package Logic.MainPage

import Services.IState

sealed interface IMainPageState : IState {
    data object Chats : IMainPageState
    data object Settings : IMainPageState
    data object Contacts : IMainPageState
    data class Error(val mes : String) : IMainPageState

}