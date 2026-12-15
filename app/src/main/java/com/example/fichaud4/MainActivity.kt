package com.example.fichaud4

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setContentView(R.layout.activity_main)

        val btnEj1 = findViewById<Button>(R.id.btnEj1)
        val btnEj2 = findViewById<Button>(R.id.btnEj2)
        val btnEj3 = findViewById<Button>(R.id.btnEj3)
        val btnEj4 = findViewById<Button>(R.id.btnEj4)
        val btnEj5 = findViewById<Button>(R.id.btnEj5)
        val btnEj6 = findViewById<Button>(R.id.btnEj6)
        val btnEj7 = findViewById<Button>(R.id.btnEj7)
        val btnEj8 = findViewById<Button>(R.id.btnEj8)
        val btnEj9 = findViewById<Button>(R.id.btnEj9)

        btnEj1.setOnClickListener {
            val intent = Intent(this, Ej1::class.java)
            startActivity(intent)
        }

    }
}