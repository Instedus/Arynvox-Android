package com.example.arynvox.di

import Logic.OnBoarding.OnBoardingModel
import Services.ApplicationState
import android.app.Activity
import androidx.activity.ComponentActivity
import androidx.lifecycle.ViewModelProvider
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ActivityComponent
import dagger.hilt.android.scopes.ActivityScoped

@Module
@InstallIn(ActivityComponent::class)
object AppModule {

    @Provides
    @ActivityScoped
    fun provideApplicationState(
        activity: Activity
    ): ApplicationState {
        val onboarding =
            ViewModelProvider(activity as ComponentActivity)[OnBoardingModel::class.java]

        return ApplicationState(onboarding)
    }
}