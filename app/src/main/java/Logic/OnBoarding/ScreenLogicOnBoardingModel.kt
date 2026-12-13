package Logic.OnBoarding

import Views.IScreenLogic
import Views.ScreenView
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import dagger.hilt.android.scopes.ActivityScoped
import javax.inject.Inject


@ActivityScoped
class ScreenLogicOnBoardingModel @Inject constructor() : IScreenLogic{
    private var currentView by mutableStateOf<ScreenView?>(null)

    override fun ChangeView(view: ScreenView){
        currentView = view
    }

    @Composable
    override fun Display(){
        currentView?.Display()
    }
}