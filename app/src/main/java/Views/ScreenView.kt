package Views

import Services.ILogicProvider
import androidx.compose.runtime.Composable

abstract class ScreenView(provider: ILogicProvider){
    @Composable
    abstract fun Display()

    abstract fun InjectLogic(provider: ILogicProvider)

    abstract fun GetScreenPath() : String
}

interface ScreenViewParam<T>{
    @Composable
    open fun Display(param : T)
}