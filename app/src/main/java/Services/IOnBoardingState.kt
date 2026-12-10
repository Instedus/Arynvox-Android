package Services

sealed interface IOnBoardingState {
    data object Welcome : IOnBoardingState
    data object Loading : IOnBoardingState
    data object Ready : IOnBoardingState
    data class Error(val mes : String) : IOnBoardingState
}