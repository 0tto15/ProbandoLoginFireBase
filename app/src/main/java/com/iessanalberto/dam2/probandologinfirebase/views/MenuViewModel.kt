package com.iessanalberto.dam2.probandologinfirebase.views

import android.app.Person
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import com.iessanalberto.dam2.probandologinfirebase.models.Persona
import com.iessanalberto.dam2.probandologinfirebase.states.MenuState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

class MenuViewModel: ViewModel() {
    private val _menuState = MutableStateFlow(MenuState())
    val menuState: StateFlow<MenuState> = _menuState.asStateFlow()

    val db = Firebase.firestore

    // Métodos para cambiar los valores dle MainState
    fun onNombreChanged (nombre: String ) {
        _menuState.update { it.copy(nombre = nombre)  }
    }

    fun buscar() {
        var persona: Persona = Persona ()
        _menuState.update { it.copy(isLoading = true) }

        viewModelScope.launch {
            val documents = db.collection("Alumnos") // nombre de la coleccion
                .whereEqualTo("nombre",_menuState.value.nombre) // campo nombre
                .get()
                .await()

            // TODO PARA INSERTAR
            /**
             * db.collection("Alumnos").add() // Puedo pasarle un objeto o tambien puedo añadirle un .await
             */

            // TODO PARA ACTUALIZAR
            /**
             * db.collection("Alumnos").document("Ana")
             *                 .update("apellidos","Álvarez")
             */

            // TODO PARA ELIMINAR
            /**
             *  db.collection("Alumnos").document("Ana").delete()
             */

            // TODO PARA MENSAJE DE ERROR
            /** documents es una lista, valores recuperados, si no hay nada pues:
             *   if (documents.isEmpty) {
             *      // mensajeError
             *   } else {
             *     // For con busqueda y sus respectivos updates.
             *  }
             */

            for (document in documents) {
                persona = document.toObject(Persona::class.java)
            }
            _menuState.update { it.copy(
                isLoading = false,
                apellidos = persona.apellidos
            ) }

        }
    }

    // Forma de agregar
    fun insertar() {
        _menuState.update { it.copy(isLoading = true) }

        viewModelScope.launch {

            try {
                val persona = Persona(nombre = "Julian", apellidos = "Gutierrez")
                db.collection("profesores").add(persona).await()
                _menuState.update { it.copy(isLoading = false) }
            } catch( exception: Exception ) {
                _menuState.update { it.copy(errorMessage = "Algo fue mal ${exception.message}",
                    isLoading = false) }
            }


        }

    }
}