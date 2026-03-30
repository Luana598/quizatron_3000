package com.aulasandroid.quizatron.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.aulasandroid.quizatron.screens.quiz.Question
import com.aulasandroid.quizatron.screens.quiz.QuizScreenViewModel

@Composable
fun cardPergunta( question: Question,
                 viewModel: QuizScreenViewModel) {
    Card(modifier = Modifier.width(300.dp)
        .height(270.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFFFFFFF)
        ),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {

        Column(modifier =  Modifier.fillMaxWidth()
            .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = question.statement
            )
        }

        Column(modifier =  Modifier.fillMaxWidth()) {

            for (alternativas in question.options){
                BotaoResposta(
                    alternativas.text,
                    alternativas.isCorrect,
                    opcaoSelecionada = {
                         if (alternativas.isCorrect){
                             viewModel.addPoint(1)
                         }
                        viewModel.nextQuestion()}
                )

            }
        }
    }
}