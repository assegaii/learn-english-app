package ru.tiredcat.learnenglishapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.tiredcat.learnenglishapp.R
import ru.tiredcat.learnenglishapp.ui.components.AnswerButton
import ru.tiredcat.learnenglishapp.ui.components.AnswerState
import ru.tiredcat.learnenglishapp.ui.components.ResultDialog
import ru.tiredcat.learnenglishapp.viewmodel.QuizUiState
import ru.tiredcat.learnenglishapp.viewmodel.QuizViewModel


@Composable
fun QuizScreen(
    viewModel: QuizViewModel,
    onExit: () -> Unit
) {
    var isExiting by remember { mutableStateOf(false) }

    var answerStates by remember { mutableStateOf(listOf<AnswerState>()) }

    var isAnswered by remember { mutableStateOf(false) }

    var showDialog by remember { mutableStateOf(false) }
    var isAnswerCorrect by remember { mutableStateOf(false) }
    val uiState = viewModel.uiState

    val readyState by remember(uiState) {
        derivedStateOf { uiState as? QuizUiState.Ready }
    }

    LaunchedEffect(readyState?.wordEn, readyState?.optionsRu) {
        val options = readyState?.optionsRu.orEmpty()
        answerStates = options.map { AnswerState.NORMAL }
        isAnswered = false
        showDialog = false
    }

    fun onOptionSelected(selected: String) {
        if (isAnswered) return
        isAnswered = true
        val correctTranslation = readyState?.correctTranslationRu.orEmpty()
        val options = readyState?.optionsRu.orEmpty()

        val isCorrect = selected == correctTranslation
        val newStates = options.map { option ->
            when {
                option == correctTranslation -> AnswerState.CORRECT
                option == selected && !isCorrect -> AnswerState.WRONG
                else -> AnswerState.NORMAL
            }
        }
        answerStates = newStates
        isAnswerCorrect = isCorrect
        showDialog = true
    }

    fun loadNextQuestion() {
        // Пока просто сбрасываем состояния (позже будет запрос нового слова)
        viewModel.loadNewQuestion()
    }

    when (uiState) {
        is QuizUiState.Loading -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }

        is QuizUiState.Error -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = uiState.message,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(16.dp)
                    )
                    Button(onClick = { viewModel.loadNewQuestion() }) {
                        Text("Повторить")
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Button(onClick = { onExit() }) {
                        Text("Назад")
                    }
                }
            }
        }

        is QuizUiState.Ready -> {
            val options = uiState.optionsRu
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = {
                            if (!isExiting) {
                                isExiting = true
                                onExit()
                            }
                        }
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.close),
                            contentDescription = "Закрыть"
                        )
                    }
                    Spacer(modifier = Modifier.width(24.dp))
                }
                Spacer(modifier = Modifier.height(96.dp))
                Text(
                    text = uiState.wordEn,
                    fontSize = 64.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(64.dp))

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    options.forEachIndexed { index, option ->
                        AnswerButton(
                            number = index + 1,
                            text = option,
                            onClick = { onOptionSelected(option) },
                            state = answerStates.getOrNull(index) ?: AnswerState.NORMAL,
                            enabled = !isAnswered
                        )
                    }
                }
                Spacer(modifier = Modifier.weight(1f))
//                if (!isAnswered) {
//                    Button(
//                        onClick = {},
//                        modifier = Modifier
//                            .fillMaxWidth()
//                            .padding(horizontal = 16.dp)
//                            .height(70.dp),
//                        shape = RoundedCornerShape(22.dp),
//                        colors = ButtonDefaults.buttonColors(
//                            containerColor = Color(0xFF2574FF)
//                        ),
//                        enabled = !isAnswered
//                    ) {
//                        Text(
//                            text = "SKIP",
//                            fontSize = 20.sp,
//                            fontWeight = FontWeight.Bold
//                        )
//                    }
//                }
                ResultDialog(
                    visible = showDialog,
                    isCorrect = isAnswerCorrect,
                    onContinue = { loadNextQuestion() }
                )
            }
        }
    }
}