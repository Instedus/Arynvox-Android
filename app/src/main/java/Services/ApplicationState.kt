package Services

import Views.ScreenView
import Views.Screens.ScreensProvider
import androidx.compose.runtime.Composable

class ApplicationState {

    private var currentScreenView : ScreenView = ScreensProvider.WelcomeScreen

    @Composable
    fun ChangeState(screen : ScreenView){
        currentScreenView = screen
    }

    @Composable
    fun Display(){
        currentScreenView.Display()
    }
}