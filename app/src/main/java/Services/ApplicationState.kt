package Services

import Logic.OnBoarding.OnBoardingModel

class ApplicationState {
    private var _currentState : IState = OnBoardingModel()

    open fun StartLifeTime(){

    }
}