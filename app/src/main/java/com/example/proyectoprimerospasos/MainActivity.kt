package com.example.proyectoprimerospasos

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    private lateinit var textViewStudent: TextView
    private lateinit var buttonRandom: Button

    // Lista de alumnos
    private val alumnosOriginal = listOf(
        "UNAI ALIAGA ",
        "JOSE ARANDA ",
        "CARLOS BARRERA ",
        "DANIEL BELTRAN ",
        "DAVID BERLINCHES ",
        "IVAN BERMEJO ",
        "CARLOS BERMUDEZ "
    )

    // Lista mutable para ir quitando los que ya han salido
    private val alumnosRestantes = alumnosOriginal.toMutableList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        textViewStudent = findViewById(R.id.textViewStudent)
        buttonRandom = findViewById(R.id.buttonRandom)

        buttonRandom.setOnClickListener {
            if (alumnosRestantes.isNotEmpty()) {
                val alumnoAleatorio = alumnosRestantes.random()
                textViewStudent.text = "El alumno elegido es:\n\n$alumnoAleatorio"
                alumnosRestantes.remove(alumnoAleatorio)
            } else {
                textViewStudent.text = "Todos los alumnos han sido seleccionados.\n Pulsa otra vez para reiniciar la lista."
                alumnosRestantes.addAll(alumnosOriginal)
            }
        }
    }
}

