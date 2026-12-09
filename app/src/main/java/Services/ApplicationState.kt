package Services

import Views.ScreenView
import Views.Screens.ScreensProvider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

class ApplicationState {
    private var currentScreenView by mutableStateOf<ScreenView>(
        ScreensProvider.WelcomeScreen
    )

    fun ChangeState(screen : ScreenView){
        currentScreenView = screen
    }

    @Composable
    fun Display(){
        currentScreenView.Display()
    }
}