package Views

import androidx.compose.runtime.Composable

interface IScreenLogic {
    fun ChangeView(view: ScreenView)
    @Composable
    fun Display()
}