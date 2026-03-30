package com.aulasandroid.quizatron.screens.quiz

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch


data class Alternative(
    val text: String,
    val isCorrect: Boolean
)

data class Question(
    val id: Int,
    val statement: String, //Enunciado
    val options: List<Alternative>
)

class QuizScreenViewModel : ViewModel() {
    private val questionList = listOf(
        Question(
            id = 1,
            statement = "Quais são as casas de hogwarts de Harry Potter e Draco Malfoy?",
            options = listOf(
                Alternative("Grifinória e Sonserina", true),
                Alternative("Sonserina e Grifinória", false),
                Alternative("Grifinória e Corvinal", false),
                Alternative("Corvinal e Sonserina", false)
            )
        ),
        Question(
            id = 2,
            statement = "Qual o nome do gato de estimação de Hermione Granger?",
            options = listOf(
                Alternative("Bichano", false),
                Alternative("Bichento", true),
                Alternative("Bolota", false),
                Alternative("Perebas", false)
            )
        ),
        Question(
            id = 3,
            statement = "Qual é o melhor personagem?",
            options = listOf(
                Alternative("Ron Weasley", false),
                Alternative("Harrry Potter", false),
                Alternative("Hermione Granger", true),
                Alternative("Draco Malfoy", false)
            )
        )
    )

    private val _currentQuestion = mutableStateOf(questionList[0])
    val currentQuestion: State<Question> = _currentQuestion

    private var currentIndex = 0

    private val _totalPointsState = mutableStateOf(0)
    val totalPoints: State<Int> = _totalPointsState
    fun addPoint(point: Int){
        _totalPointsState.value += point
    }

    fun nextQuestion() {
        viewModelScope.launch {
            delay(250)

            if (currentIndex < questionList.size - 1) {
                currentIndex++
                _currentQuestion.value = questionList[currentIndex]
            } else {
            }
        }
    }
}