package Logic.OnBoarding

import Services.IState

sealed interface IOnBoardingState {
    data object Welcome : IOnBoardingState, IState
    data object Loading : IOnBoardingState, IState
    data object Ready : IOnBoardingState, IState
    data class Error(val mes : String) : IOnBoardingState, IState
}