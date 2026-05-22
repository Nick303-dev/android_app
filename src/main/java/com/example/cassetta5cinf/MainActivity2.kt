package com.example.cassetta5cinf

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val primoNumero: EditText = findViewById(R.id.inputPrimoNumero)
        val secondoNumero: EditText = findViewById(R.id.inputSecondoNumero)
        val risultato: TextView = findViewById(R.id.testoRisultato)

        val textWatcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                calcolaSomma(primoNumero, secondoNumero, risultato)
            }
            override fun afterTextChanged(s: Editable?) {}
        }

        primoNumero.addTextChangedListener(textWatcher)
        secondoNumero.addTextChangedListener(textWatcher)
    }

    private fun calcolaSomma(input1: EditText, input2: EditText, viewRisultato: TextView) {
        val n1 = input1.text.toString().toIntOrNull() ?: 0
        val n2 = input2.text.toString().toIntOrNull() ?: 0
        val somma = n1 + n2
        viewRisultato.text = getString(R.string.risultato_label, somma)
    }
}
