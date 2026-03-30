package com.aulasandroid.quizatron

import android.R.attr.type
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.aulasandroid.quizatron.screens.quiz.QuizScreenViewModel
import com.aulasandroid.quizatron.screens.telaInicial
import com.aulasandroid.quizatron.screens.quiz.telaQuiz
import com.aulasandroid.quizatron.screens.telaResultado
import com.aulasandroid.quizatron.ui.theme.QuizatronTheme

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
                        startDestination = "home"
                    ){
                        composable("home"){ telaInicial(navController)}
                        composable("quiz"){ telaQuiz(navController, viewModel = QuizScreenViewModel()) }
                        composable("resultado/{points}", arguments = listOf(navArgument("points"){
                            type = NavType.IntType
                        }))

                        {  val points = it.arguments?.getInt("points") ?: 0
                            telaResultado(navController, points)}
                    }

                }
            }
        }
    }
}

