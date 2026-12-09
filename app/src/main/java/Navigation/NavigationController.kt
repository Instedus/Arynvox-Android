package Navigation

import Views.ScreenView
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController

class NavigationController {

    fun ConstructScreens() : List<ScreenView>{
        return ScreensProvider.ConstrustScreen()
    }

    @Composable
    fun BuildController(modifier: Modifier, controller: NavHostController){
        val hostBuilder = NavHostBuilder( controller
            ,ConstructScreens(),
            modifier)

        hostBuilder.BuildHost()
    }
}