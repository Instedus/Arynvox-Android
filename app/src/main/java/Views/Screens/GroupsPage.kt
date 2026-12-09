package Views.Screens

import Services.ILogicProvider
import Views.ScreenView
import androidx.compose.runtime.Composable

class GroupsPage(provider: ILogicProvider) : ScreenView(provider) {
    @Composable
    override fun Display() {
        TODO("Not yet implemented")
    }

    override fun InjectLogic(provider: ILogicProvider) {
        TODO("Not yet implemented")
    }

    override fun GetScreenPath(): String {
        return  "GroupsPage"
    }
}