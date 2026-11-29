package Navigation

import Views.ScreenView
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

class NavHostBuilder (val navigationController: NavHostController,
                      val navScreens : List<ScreenView>,
                      val modifier: Modifier
){

    @Composable
    fun BuildHost(){
        NavHost(
            navController = this.navigationController,
            startDestination = this.navScreens.first().GetScreenPath(),
            modifier
        ){
            navScreens.forEach { screen ->
                composable (screen.GetScreenPath()) {
                    screen.Display()
                }
            }
        }
    }
}