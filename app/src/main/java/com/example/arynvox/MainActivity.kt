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
import android.view.Display

class MainActivity : ComponentActivity()
{
    private lateinit var appState : ApplicationState

    private lateinit var screenLogic: ScreenLogic
    
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        appState = ApplicationState(ViewModelProvider(this).get(OnBoardingModel::class.java))

        setContent {
            ArynvoxTheme {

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
