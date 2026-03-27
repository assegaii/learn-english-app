package ru.tiredcat.learnenglishapp.data.repository

import android.content.Context
import android.util.Log
import com.google.gson.Gson
import ru.tiredcat.learnenglishapp.data.model.Word

object WordRepository {
    private var words: List<Word> = emptyList()
    private const val TAG = "WordRepository"

    fun init(context: Context) {
        if (words.isNotEmpty()) return
        try {
            val json = context.assets.open("words.json").bufferedReader().use { it.readText() }
            words = Gson().fromJson(json, Array<Word>::class.java).toList()
            Log.d(TAG, "Loaded ${words.size} words")
            if (words.isEmpty()) {
                Log.e(TAG, "Список слов пуст! Проверь содержимое JSON.")
            }
        } catch (e: Exception) {
            Log.e(TAG, "Ошибка загрузки слов", e)
        }
    }

    fun getAll(): List<Word> = words

    fun getRandomWordResult(): Result<Word> {
        if (words.isEmpty()) {
            val msg = "Словарь пуст. Проверь `assets/words.json` и вызов WordRepository.init(context)."
            Log.e(TAG, msg)
            return Result.failure(IllegalStateException(msg))
        }
        return Result.success(words.random())
    }

    fun getRandomWords(count: Int, exclude: Word? = null): List<Word> {
        val filtered = if (exclude != null) words.filter { it.en != exclude.en } else words
        if (filtered.isEmpty() || count <= 0) return emptyList()
        return filtered.shuffled().take(minOf(count, filtered.size))
    }
}