package com.aulasandroid.quizatron.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedButton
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
fun telaQuiz(navController: NavController) {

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
                    text = "Pergunta 1 de 3",
                    fontWeight = FontWeight.Bold
                )
            }
        }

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
                    text = "Qual é a capital do Brasil?"
                )
            }

            Column(modifier =  Modifier.fillMaxWidth()) {

                OutlinedButton(onClick = {},
                    modifier = Modifier.fillMaxWidth()
                        .padding(horizontal = 12.dp),
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(1.dp, Color(182, 182, 182, 255)),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White,
                        contentColor = Color.Black,
                    )){
                    Text(
                        text = "Rio de Janeiro",
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                OutlinedButton(onClick = {},
                    modifier = Modifier.fillMaxWidth()
                        .padding(horizontal = 12.dp),
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(1.dp, Color(182, 182, 182, 255)),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White,
                        contentColor = Color.Black,
                    )) {
                    Text(
                        text = "São Paulo",
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                OutlinedButton(onClick = {},
                    modifier = Modifier.fillMaxWidth()
                        .padding(horizontal = 12.dp),
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(1.dp, Color(182, 182, 182, 255)),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White,
                        contentColor = Color.Black,
                    )) {
                    Text(
                        text = "Brasília",
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                OutlinedButton(onClick = {},
                    modifier = Modifier.fillMaxWidth()
                        .padding(horizontal = 12.dp),
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(1.dp, Color(182, 182, 182, 255)),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White,
                        contentColor = Color.Black,
                    )) {
                    Text(
                        text = "Belo horizonte",
                        modifier = Modifier.fillMaxWidth()
                    )
                }

            }
        }
    }

}
