package com.aulasandroid.quizatron.screens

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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.aulasandroid.quizatron.R

@Composable
fun telaResultado(navController: NavController,
                  points: Int) {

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
                    text = "Bom trabalho!",
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Text(
            text = "Você acertou $points de 3 perguntas!",
            fontWeight = FontWeight.Bold
        )

        Button(onClick = {
            navController.navigate("home")
        },
            colors = ButtonDefaults.buttonColors(
                Color(106, 206, 156, 255)
            ),
            modifier = Modifier.padding( 32.dp),
            elevation = ButtonDefaults.buttonElevation(4.dp)) {
            Text(text = "JOGAR NOVAMENTE",
                fontWeight = FontWeight.Bold)
        }

    }

}
