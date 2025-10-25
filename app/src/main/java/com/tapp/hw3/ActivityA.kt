package com.tapp.hw3

import android.content.Intent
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
            intent.putExtra("Color", editA.text.toString())
            startActivity(intent)
            
        }

        generateA.setOnClickListener {
            val color = generateRandomColor()
            editA.setText(color)

        }
    }
    fun generateRandomColor(): String{
        val colorList = arrayListOf("#FF0000", "#00FF00", "#0000FF", "#FFFF00", "#FF00FF", "#00FFFF",
            "#000000", "#FFFFFF", "#808080", "#FFA500", "#800080", "#FFC0CB", "#A52A2A", "#008000",
            "#000080",)
        val randomColor = colorList.random()
        return randomColor
    }
}