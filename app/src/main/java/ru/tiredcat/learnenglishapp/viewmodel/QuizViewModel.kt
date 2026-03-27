package ru.tiredcat.learnenglishapp.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import ru.tiredcat.learnenglishapp.data.repository.WordRepository

sealed interface QuizUiState {
    data object Loading : QuizUiState

    data class Ready(
        val wordEn: String,
        val correctTranslationRu: String,
        val optionsRu: List<String>
    ) : QuizUiState

    data class Error(
        val message: String
    ) : QuizUiState
}

class QuizViewModel : ViewModel() {

    var uiState: QuizUiState by mutableStateOf(QuizUiState.Loading)
        private set

    init {
        loadNewQuestion()
    }

    fun loadNewQuestion() {
        uiState = QuizUiState.Loading
        val wordResult = WordRepository.getRandomWordResult()

        uiState = wordResult.fold(
            onSuccess = { word ->
                val distractors = WordRepository.getRandomWords(3, word)
                val distractorsTranslations = distractors.map { it.ru }

                val correctTranslation = word.ru
                val options = (listOf(correctTranslation) + distractorsTranslations)
                    .distinct()
                    .shuffled()

                if (options.isEmpty()) {
                    QuizUiState.Error("Не удалось сформировать варианты ответа.")
                } else {
                    QuizUiState.Ready(
                        wordEn = word.en,
                        correctTranslationRu = correctTranslation,
                        optionsRu = options
                    )
                }
            },
            onFailure = { e ->
                QuizUiState.Error(e.message ?: "Ошибка загрузки словаря.")
            }
        )
    }
}