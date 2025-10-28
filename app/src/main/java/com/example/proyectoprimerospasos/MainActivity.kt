package com.example.proyectoprimerospasos

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    class MainActivity : AppCompatActivity() {
        private lateinit var textViewStudent: TextView
        private lateinit var buttonRandom: Button

        // Lista de alumnos
        private val alumnos = listOf(
            "UNAI ALIAGA ",
            "JOSE ARANDA ",
            "CARLOS BARRERA ",
            "DANIEL BELTRAN ",
            "DAVID BERLINCHES ",
            "IVAN BERMEJO ",
            "CARLOS BERMUDEZ "
        )

        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            setContentView(R.layout.activity_main)

            textViewStudent = findViewById(R.id.textViewStudent)
            buttonRandom = findViewById(R.id.buttonRandom)

            buttonRandom.setOnClickListener {
                val alumnoAleatorio = alumnos.random()
                textViewStudent.text = "El alumno elegido es:\n\n$alumnoAleatorio"
            }
        }
    }
}