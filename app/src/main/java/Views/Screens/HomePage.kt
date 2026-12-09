package Views.Screens

import Services.ILogicProvider
import Views.ScreenView
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.arynvox.data.local.ArynvoxDatabase
import androidx.compose.foundation.lazy.items

class HomePage(provider: ILogicProvider) : ScreenView(provider) {
    @Composable
    override fun Display() {
        val context = LocalContext.current

        val chatDao = remember {
            ArynvoxDatabase.getInstance(context).chatDao()
        }

        val chats by chatDao.observeChats().collectAsState(initial = emptyList())

        LazyColumn(modifier = Modifier.fillMaxSize()) {
            if (chats.isEmpty()) {
                item {
                    Text(
                        text = "Пока нет чатов",
                        modifier = Modifier.padding(24.dp)
                    )
                }
            }

            items(chats, key = { it.id }) { chat ->
                Text(
                    text = chat.peerId,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                )
            }
        }
    }

    override fun InjectLogic(provider: ILogicProvider) {
        TODO("Not yet implemented")
    }

    override fun GetScreenPath(): String {
        return "HomePage"
    }
}