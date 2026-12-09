package Views.Screens

import Logic.ChatPageLogic
import Logic.ContactsPageLogic
import Logic.GoupsPageLogic
import Logic.HomePageLogic
import Logic.LoadingPageLogic
import Logic.MainPageLogic
import Logic.SettingsPageLogic
import Logic.WelcomePageLogic
import Views.ScreenView

object ScreensProvider {
    val ChatScreen = ChatPage(ChatPageLogic())

    val ContactsScreen = ContactsPage(ContactsPageLogic())

    val GroupsScreen = GroupsPage(GoupsPageLogic())

    val HomeScreen = HomePage(HomePageLogic())

    val LoadingScreen = LoadingPage(LoadingPageLogic())

    val MainScreen = MainPage(MainPageLogic())

    val SettingsScreen = SettingsPage(SettingsPageLogic())

    val WelcomeScreen = WelcomePage(WelcomePageLogic())

    fun ConstrustScreen() : List<ScreenView>{
        return listOf(
            ChatScreen,
            ContactsScreen,
            GroupsScreen,
            HomeScreen,
            LoadingScreen,
            MainScreen,
            SettingsScreen,
            WelcomeScreen
        )
    }
}