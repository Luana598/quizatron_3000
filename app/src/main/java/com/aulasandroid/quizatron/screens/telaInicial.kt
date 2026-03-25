package com.aulasandroid.quizatron.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.aulasandroid.quizatron.R


@Composable
fun telaInicial(navController: NavController) {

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

        Text(
            text = "QUIZATRON 3000",
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp
        )

        Button(onClick = {
            navController.navigate("quiz")
        },
            colors = ButtonDefaults.buttonColors(
                Color(247, 110, 252, 255)
            ),
            modifier = Modifier.padding(vertical = 32.dp)) {
            Text(text = "COMECAR!",
                fontWeight = FontWeight.Bold)
        }
    }

}
