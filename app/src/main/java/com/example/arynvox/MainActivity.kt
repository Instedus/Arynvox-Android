package com.example.arynvox

import Services.ApplicationState
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModelProvider
import com.example.arynvox.ui.theme.ArynvoxTheme
import Logic.OnBoarding.OnBoardingModel
import Views.ScreenLogic
import Views.ScreenView
import Views.Screens.InitializeScreens
import Views.Screens.WelcomePage
import android.view.Display
import androidx.lifecycle.lifecycleScope
import javax.inject.Inject
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity()
{
    @Inject
    lateinit var screenLogic: ScreenLogic

    @Inject
    lateinit var initializeScreens: InitializeScreens

    @Inject
    lateinit var applicationState: ApplicationState

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        initializeScreens.Init(lifecycleScope)

        setContent {
            ArynvoxTheme {
                screenLogic.Display()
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

    }
}
