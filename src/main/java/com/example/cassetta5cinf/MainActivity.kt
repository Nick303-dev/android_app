package com.example.cassetta5cinf

import android.content.Intent
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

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
        val nameInput: EditText = findViewById(R.id.TextInput)
        val testoSaluto: TextView = findViewById(R.id.testoSaluto)
        val btn: Button = findViewById(R.id.button)
        btn.setOnClickListener {
            val name = nameInput.text.toString()
            testoSaluto.text = getString(R.string.greeting, name)

            val toast = Toast.makeText(this, getString(R.string.greeting, name), Toast.LENGTH_LONG)
            toast.setGravity(Gravity.TOP, 0, 100)
            toast.show()
        }
        val btnNewActivity: Button = findViewById(R.id.button_new_activity)
        btnNewActivity.setOnClickListener {
            val intent = Intent(this, MainActivity3::class.java)
            startActivity(intent)
        }

        val btnVaiSomma: Button = findViewById(R.id.btn_vai_somma)
        btnVaiSomma.setOnClickListener {
            val intent = Intent(this, MainActivity2::class.java)
            startActivity(intent)
        }
    }
}
