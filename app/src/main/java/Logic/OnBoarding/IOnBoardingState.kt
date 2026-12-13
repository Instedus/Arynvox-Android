package Logic.OnBoarding

import Services.IState

sealed interface IOnBoardingState : IState {
    data object Welcome : IOnBoardingState
    data object Loading : IOnBoardingState
    data object Ready : IOnBoardingState
    data class Error(val mes : String) : IOnBoardingState
}