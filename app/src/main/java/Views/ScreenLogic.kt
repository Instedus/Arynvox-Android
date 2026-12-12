package Views

import Services.ApplicationState
import Views.Screens.MainPage
import Views.Screens.WelcomePage
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.example.arynvox.MainActivity
import dagger.hilt.android.scopes.ActivityScoped
import jakarta.inject.Inject

@ActivityScoped
class ScreenLogic @Inject constructor(val stateToObserv : ApplicationState){
    val MainScreen : MainPage = MainPage()
    val WelcomeScreen : WelcomePage = WelcomePage()

    @Composable
    fun Display(){

    }
}