package com.example.arynvox

import Services.ApplicationState
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.arynvox.ui.theme.ArynvoxTheme

class MainActivity : ComponentActivity()
{
    private val appState : ApplicationState = ApplicationState()
    
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArynvoxTheme {
                appState.StartLifeTime()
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
