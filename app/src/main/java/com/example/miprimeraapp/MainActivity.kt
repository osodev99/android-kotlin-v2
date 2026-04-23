package com.example.miprimeraapp

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.textfield.TextInputEditText

const val TAG = "CONSOLA"

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btn = findViewById<Button>(R.id.button)
        val email = findViewById<TextInputEditText>(R.id.etUsername)
        val pass = findViewById<TextInputEditText>(R.id.etPassword)

        btn.setOnClickListener {
            Toast.makeText(
                this,
                "${email.text.toString()} - ${pass.text.toString()}",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}


// inmutables
//val edades = listOf(12,23,32,13,31)
//val indexs = mutableListOf<Int>()
//
// mutables
//var correo = "juan@gmail.com"
//correo = "rosa@gmail.com"
//
//for (i in 0 until 5) {
//    indexs.add(i)
//}
//
//for(edad in edades) {
//    Log.e("CONSOLA", "Edad es $edad")
//}
//
//for(i in edades.indices) {
//    Log.e("CONSOLA", "Edad es ${edades[i]} y esta en la posicion $i")
//}
//val TAG = "CONSOLA"
//when('z') {
//    'a' -> {
//        Log.e(TAG, "Es la letra a")
//    }
//    'e' -> {
//        Log.e(TAG, "Es la letra a")
//    }
//    else -> Log.e(TAG, "Letra no conocida")
//}
//
//Log.e("CONSOLA", "$edades - $indexs")

//customOpe(1, 2) { x1, x2 -> x1 + x2 }
//customOpe(1, 2) { x1, x2 -> x1 - x2 }
//customOpe(1, 2) { x1, x2 -> x1 * x2 }
//customOpe(1, 2) { x1, x2 -> x1 / x2 }

//fun customOpe(a: Int, b: Int, ope: (n1: Int, n2: Int) -> Int) {
//    val r = ope(a, b)
//    Log.e(TAG, "customOpe: $r")
//}
//listOf("rojo", "verde", "azul").forEach { data ->
//    Log.e(TAG, "onCreate: $data")
//}
//
//val newList = listOf("rojo", "verde", "azul").map { it.length }
//Log.e(TAG, "onCreate: $newList")