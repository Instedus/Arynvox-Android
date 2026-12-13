package Views

import Services.IApplicationState
import Services.IState
import androidx.compose.runtime.Composable
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

abstract class ScreenView (private val applicationState: IApplicationState<IState>,
                           private val scope: CoroutineScope,
                           private val logic: IScreenLogic){
    private var observationJob : Job? = null

    protected abstract fun Matches(state: IState): Boolean

    fun StartToObserv(){
        if(observationJob?.isActive == true){
            return
        }

        observationJob = scope.launch {
            applicationState.currentState.collect { state ->
                if (Matches(state)) {
                    OnSelected()
                }
            }
        }
    }


    @Composable
    abstract fun Display()

    abstract fun GetScreenPath() : String

    fun OnSelected() : Unit{
        logic.ChangeView(this)
    }
}

interface ScreenViewParam<T>{
    @Composable
    open fun Display(param : T)
}