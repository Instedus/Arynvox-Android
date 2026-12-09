package Views.Screens

import Services.ILogicProvider
import Views.ScreenView
import androidx.compose.runtime.Composable

class SettingsPage(provider: ILogicProvider) : ScreenView(provider) {
    @Composable
    override fun Display() {

    }

    override fun InjectLogic(provider: ILogicProvider) {
        TODO("Not yet implemented")
    }

    override fun GetScreenPath(): String {
        return "SettingsPage"
    }
}