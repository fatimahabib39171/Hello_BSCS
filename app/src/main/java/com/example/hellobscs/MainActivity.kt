package com.example.hellobscs

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.Toast

class MainActivity : AppCompatActivity()
{
    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val btnWelcome: Button = findViewById(R.id.btnWelcome)

        btnWelcome.setOnClickListener {
            Toast.makeText(
                this,
                "Welcome to My Application!",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
