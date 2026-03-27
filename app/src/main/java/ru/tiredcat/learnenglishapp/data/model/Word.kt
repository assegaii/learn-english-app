package ru.tiredcat.learnenglishapp.data.model

data class Word(
    val en: String,
    val ru: String,
    val tr: String? = null,
    val id: Int = 0
)