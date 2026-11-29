package com.example.arynvox

import Navigation.NavigationController
import Views.ScreenView
import Views.Screens.ChatPage
import Views.Screens.ContactsPage
import Views.Screens.GroupsPage
import Views.Screens.HomePage
import Views.Screens.LoadingPage
import Views.Screens.MainPage
import Views.Screens.SettingsPage
import Views.Screens.WelcomePage
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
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
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.arynvox.ui.theme.ArynvoxTheme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Contacts
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity()
{
    enum class AppState{
        Loading,
        NeedsSetup,
        Ready
    }

    private var appState by mutableStateOf(AppState.NeedsSetup)

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArynvoxTheme {
                when(appState){
                    AppState.NeedsSetup -> WelcomePage().Display()
                    AppState.Loading -> LoadingPage().Display()
                    AppState.Ready -> MainPage().Display()
                }
            }
        }
    }

//    @Preview(showBackground =  true)
//    @Composable()
//    fun DisplayPreview(){
//        MainPage().Display()
//    }

    @Preview(showBackground = true)
    @Composable()
    fun DisplayPreviewWelcomePage(){
        WelcomePage().Display()
    }
}
