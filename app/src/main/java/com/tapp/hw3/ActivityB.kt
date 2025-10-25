package com.tapp.hw3

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.graphics.toColorInt


class ActivityB : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_b)
        val openC = findViewById<Button>(R.id.openC)
        val Bfone = findViewById<ConstraintLayout>(R.id.main)
        val color = intent.getStringExtra("Color")
        try{
            Bfone.setBackgroundColor(color!!.toColorInt())
        } catch (e:Exception){
            Bfone.setBackgroundColor("#00FF00".toColorInt())
        }
        openC.setOnClickListener {
            val intent = Intent(this, ActivityC::class.java)
                .setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP)
            startActivity(intent)
        }

    }
}