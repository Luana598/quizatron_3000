package com.aulasandroid.quizatron.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp


@Composable
fun BotaoResposta(alternativa: String, correta: Boolean, opcaoSelecionada: (Boolean) -> Unit) {

    var selecionada by remember(alternativa) { mutableStateOf(false) }

    var backgroundColor = when{
        !selecionada -> Color.Transparent
        correta -> Color.Green
        else -> Color.Red

    }


    OutlinedButton(onClick = {

        if (!selecionada){
            selecionada = true
            opcaoSelecionada(correta)
        }
    },
        modifier = Modifier.fillMaxWidth()
            .padding(horizontal = 12.dp),
        shape = RoundedCornerShape(10.dp),
        border = BorderStroke(1.dp, backgroundColor),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.White,
            contentColor = Color.Black,
        )) {
        Text(
            text = alternativa,
            modifier = Modifier.fillMaxWidth()
        )
    }
}
