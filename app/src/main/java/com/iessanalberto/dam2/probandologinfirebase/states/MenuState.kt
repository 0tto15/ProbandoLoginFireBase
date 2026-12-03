package com.iessanalberto.dam2.probandologinfirebase.states

data class MenuState (
    val nombre: String = "",
    val apellidos: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String = ""
)