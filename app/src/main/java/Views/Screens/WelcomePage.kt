package Views.Screens

import Logic.OnBoarding.OnBoardingModel
import Services.ApplicationState
import Services.IState
import Views.ScreenLogic
import Views.ScreenView
import android.widget.Button
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.arynvox.R
import kotlinx.coroutines.CoroutineScope

class WelcomePage(applicationState: ApplicationState, scope: CoroutineScope, logic: ScreenLogic) :
    ScreenView(applicationState, scope, logic) {
    override fun Matches(state: IState): Boolean {
        return state is OnBoardingModel
    }

    @Composable
    override fun Display() {
        val accent = colorResource(R.color.purple_500)
        val foreground = colorResource(R.color.purple_700)

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(colorResource(R.color.teal_200).copy(alpha = 0.3f))
                .padding(WindowInsets.safeDrawing.asPaddingValues())
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 24.dp, vertical = 32.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(100.dp)
                        .clip(CircleShape)
                        .background(accent.copy(alpha = 0.5f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Chat,
                        contentDescription = null,
                        tint = foreground,
                        modifier = Modifier.size(48.dp)
                    )
                }

                Spacer(Modifier.height(28.dp))
                Text(
                    text = "Arynvox",
                    color = foreground,
                    fontSize = 36.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(12.dp))
                Text(
                    text = "Общайтесь через сеть независимых серверов. Свой сервер не нужен.",
                    color = foreground,
                    textAlign = TextAlign.Center,
                    fontSize = 16.sp
                )

                Spacer(Modifier.height(48.dp))
                Button(
                    onClick = {},
                    modifier = Modifier.fillMaxWidth().height(54.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = accent)
                ) {
                    Text("Начать пользоваться")
                }
                Spacer(Modifier.height(12.dp))
                Button(
                    onClick = {},
                    modifier = Modifier.fillMaxWidth().height(54.dp)
                ) {
                    Text("Подключиться к серверу")
                }
                Spacer(Modifier.height(12.dp))
                Button(
                    onClick = {},
                    modifier = Modifier.fillMaxWidth().height(54.dp)
                ) {
                    Text("Восстановить доступ")
                }
            }
        }
    }

    override fun GetScreenPath(): String {
        return "WelcomePage"
    }
}
