package com.example.appkotlin

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }

    fun sortear(view: View) {
        val textResultado = findViewById<TextView>(R.id.text_resultado)
        val numero = Random.nextInt(until = 11) // 0 até 10
        textResultado.text = "Número Sorteado: $numero"
    }
}
