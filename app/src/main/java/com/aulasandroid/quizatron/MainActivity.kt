package com.aulasandroid.quizatron

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.aulasandroid.quizatron.screens.telaInicial
import com.aulasandroid.quizatron.screens.telaQuiz
import com.aulasandroid.quizatron.screens.telaResultado
import com.aulasandroid.quizatron.ui.theme.QuizatronTheme
import kotlin.math.round

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            QuizatronTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                   val navController = rememberNavController()

                    NavHost(
                        navController = navController,
                        startDestination = "resultado"
                    ){
                        composable("home"){ telaInicial(navController)}
                        composable("quiz"){ telaQuiz(navController) }
                        composable("resultado"){ telaResultado(navController)}
                    }

                }
            }
        }
    }
}

