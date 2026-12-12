package Views

import Services.ApplicationState
import Views.Screens.MainPage
import Views.Screens.WelcomePage
import android.view.Display
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.arynvox.MainActivity
import dagger.hilt.android.scopes.ActivityScoped
import jakarta.inject.Inject

@ActivityScoped
class ScreenLogic @Inject constructor(){
    private var currentView by mutableStateOf<ScreenView?>(null)

    fun ChangeView(view: ScreenView){
        currentView = view
    }

    @Composable
    fun Display(){
        currentView?.Display()
    }
}