package com.example.fitnessappnew

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * Main Application class for the project.
 *
 * @HiltAndroidApp starts Hilt and creates the application-level
 * dependency container used throughout the app.
 */
@HiltAndroidApp
class FitnessApplication : Application()