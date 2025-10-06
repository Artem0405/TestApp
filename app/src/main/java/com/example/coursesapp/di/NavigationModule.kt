package com.example.coursesapp.di

import com.example.coursesapp.navigation.AuthNavigatorImpl
import com.example.feature_auth.AuthNavigator
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ActivityComponent

@Module
@InstallIn(ActivityComponent::class)
abstract class NavigationModule {

    @Binds
    abstract fun bindAuthNavigator(impl: AuthNavigatorImpl): AuthNavigator
}