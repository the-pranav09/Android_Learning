package com.practice.Practiceapp

import android.R
import kotlinx.serialization.Serializable

sealed class Routs {
    @Serializable
    object Login

    @Serializable
    data class UiScreen( // data pass karne ke liye "data class" create karna compulsory hai.
        val name: String,
        val id : String,
        val pass : String
    )
}