package com.aulasandroid.quizatron.screens.quiz

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.aulasandroid.quizatron.R
import com.aulasandroid.quizatron.components.cardPergunta


@Composable
fun telaQuiz(navController: NavController, viewModel: QuizScreenViewModel) {

    val question by viewModel.currentQuestion

    Column(
        modifier = Modifier.fillMaxSize()
            .background(Color(87, 216, 239, 255)),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(

            painter = painterResource(R.drawable.quiz),
            contentDescription = "quiz icon",
            modifier = Modifier
                .size(220.dp)
                .padding(vertical = 64.dp)
        )

        Card(modifier = Modifier
            .width(200.dp)
            .padding(vertical = 16.dp),
            colors = CardDefaults.cardColors(
                Color(247, 110, 252, 255),
                contentColor = Color.White
            ),

            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Column(modifier =  Modifier.fillMaxWidth()
                .padding(vertical = 8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Pergunta ${question.id} de 3",
                    fontWeight = FontWeight.Bold
                )
            }
        }

        cardPergunta(question = question, viewModel = viewModel)

        if (question.id == 3){
            Button(onClick = {
                navController.navigate("resultado/${viewModel.totalPoints.value}")
            },
                colors = ButtonDefaults.buttonColors(
                    Color(247, 110, 252, 255)
                ),
                modifier = Modifier.padding(vertical = 32.dp)) {
                Text(text = "Ver resultado",
                    fontWeight = FontWeight.Bold)
            }
        }

    }

}
