package com.mie.quizmaster_android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.mie.quizmaster_android.ui.navigation.QuizMasterNavGraph
import com.mie.quizmaster_android.ui.theme.QuizMasterAndroidTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            QuizMasterAndroidTheme {
                QuizMasterNavGraph()
            }
        }
    }
}
