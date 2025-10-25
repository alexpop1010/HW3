package com.tapp.hw3

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class ActivityA : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_a)
        val openB = findViewById<Button>(R.id.openB)
        val editA = findViewById<EditText>(R.id.editA)
        val generateA = findViewById<Button>(R.id.generateA)
        openB.setOnClickListener {
            val intent = Intent(this, ActivityB::class.java)
                .setFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            intent.putExtra(COLOR, editA.text.toString())
            startActivity(intent)
            
        }

        generateA.setOnClickListener {
            val colorNumber = generateRandomColor()
            val colorHex = getColorHex(colorNumber)
            editA.setText(colorHex)
        }
    }
    private fun generateRandomColor(): Int {
        return Color.rgb(
            (0..255).random(),
            (0..255).random(),
            (0..255).random()
        )
    }
    fun getColorHex(colorInt: Int): String {
        return String.format("#%06X", 0xFFFFFF and colorInt)
    }
}