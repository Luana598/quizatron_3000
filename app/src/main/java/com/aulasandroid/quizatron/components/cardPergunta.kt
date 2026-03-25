package com.aulasandroid.quizatron.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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
import androidx.compose.ui.unit.dp

@Composable
fun cardPergunta() {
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