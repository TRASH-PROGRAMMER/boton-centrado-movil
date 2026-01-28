package com.example.exploaronandrindykoltin

import android.graphics.Color
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import androidx.constraintlayout.widget.ConstraintLayout

class MainActivity : AppCompatActivity() {

    private var esBlanco = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val layout = findViewById<ConstraintLayout>(R.id.layoutRoot)
        val boton = findViewById<Button>(R.id.btnCambiarColor)

        boton.setOnClickListener {
            if (esBlanco) {
                layout.setBackgroundColor(Color.parseColor("#FF9800")) // Naranja
            } else {
                layout.setBackgroundColor(Color.WHITE)
            }
            esBlanco = !esBlanco
        }
    }
}