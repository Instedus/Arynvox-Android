package Views.Screens

import Logic.MainPage.MainPageModel
import Navigation.NavigationController
import Services.ApplicationState
import Services.IState
import Views.MainAppScreensLogic
import Views.ScreenView
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.Contacts
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.rememberNavController
import com.example.arynvox.R
import kotlinx.coroutines.CoroutineScope

class MainPage(applicationState: ApplicationState, scope: CoroutineScope, logic: MainAppScreensLogic) :
    ScreenView(applicationState, scope, logic) {
    override fun Matches(state: IState): Boolean {
        return state is MainPageModel
    }

    @Composable
    @OptIn(ExperimentalMaterial3Api::class)
    override fun Display() {
        val controller = rememberNavController()

        Scaffold(modifier = Modifier.fillMaxSize(),
            containerColor = colorResource(R.color.teal_200).copy(0.3f),
            topBar = {
                TopAppBar(
                    title = {
                        Box(Modifier.fillMaxWidth().fillMaxHeight().padding(end = 15.dp).padding(vertical = 20.dp),){
                            Surface(onClick = {

                            }, Modifier.fillMaxWidth(),shape = CircleShape
                                ,color = colorResource(R.color.purple_500).copy(alpha = 0.5f)
                            ) {
                                Row(
                                    modifier = Modifier.padding(start = 6.dp, end = 16.dp, top = 6.dp, bottom = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Image(
                                        painter = painterResource(R.drawable.ic_launcher_background),
                                        contentDescription = null,
                                        contentScale = ContentScale.Crop,
                                        modifier = Modifier
                                            .size(40.dp)
                                            .clip(CircleShape)
                                    )

                                    Spacer(Modifier.width(10.dp))
                                    Text("Ник пользователя")
                                }
                            }
                        }
                    },
                    Modifier.height(100.dp),
                    colors = TopAppBarDefaults
                        .topAppBarColors(containerColor = colorResource(R.color.teal_200)
                            .copy(0.2f))
                )
            }
            , bottomBar = {
                BottomAppBar (Modifier.height(50.dp), containerColor = colorResource(R.color.teal_200).copy(0.3f)){
                    Box(Modifier.fillMaxSize(), Alignment.Center) {
                        Row() {
                            Button(onClick = {
//                                controller.navigate(ScreensProvider.HomeScreen.GetScreenPath())
                            }) {
                                Icon(Icons.Filled.Home, contentDescription = null)
//                                Text("home")
                            }

                            Spacer(Modifier.width(5.dp))

                            Button(onClick = {
//                                controller.navigate(ScreensProvider.ChatScreen.GetScreenPath())
                            }) {
                                Icon(Icons.AutoMirrored.Filled.Chat, contentDescription = null)
                            }

                            Spacer(Modifier.width(5.dp))

                            Button(onClick = {
//                                controller.navigate(ScreensProvider.GroupsScreen.GetScreenPath())
                            }) {
                                Icon(Icons.Filled.Groups, contentDescription = null)
                            }

                            Spacer(Modifier.width(5.dp))

                            Button( onClick = {
//                                controller.navigate(ScreensProvider.ContactsScreen.GetScreenPath())
                            }) {
                                Icon(Icons.Filled.Contacts, contentDescription = null)
//                                Text("contacts")
                            }

                            Spacer(Modifier.width(5.dp))

                            Button(onClick = {
//                                controller.navigate(ScreensProvider.SettingsScreen.GetScreenPath())
                            }) {
                                Icon(Icons.Filled.Settings, contentDescription = null)
//                                Text("settings")
                            }
                        }
                    }
                }
            }
        ) { innerPadding ->
            NavigationController().BuildController(Modifier.padding(innerPadding)
                , controller)
        }
    }
    override fun GetScreenPath(): String {
        return "MainPage"
    }
}