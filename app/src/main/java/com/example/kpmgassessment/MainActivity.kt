package com.example.kpmgassessment

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.example.kpmgassessment.ui.navigation.NavGraph
import com.example.kpmgassessment.ui.theme.KPMGAssessmentTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val appContainer = (application as KPMGApplication).container

        setContent {
            KPMGAssessmentTheme {
                NavGraph(container = appContainer)
            }
        }
    }
}
