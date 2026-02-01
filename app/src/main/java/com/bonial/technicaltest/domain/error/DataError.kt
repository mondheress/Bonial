package com.bonial.technicaltest.domain.error

sealed class DataError : Throwable() {
    data class Network(val code: Int) : DataError()
    object Parsing : DataError()
}