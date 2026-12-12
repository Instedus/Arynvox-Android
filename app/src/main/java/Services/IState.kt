package Services

import Views.ScreenView

interface IState {
    open fun ChangeView(view : ScreenView) : ScreenView
}