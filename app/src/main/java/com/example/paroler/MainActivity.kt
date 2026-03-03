package com.example.paroler

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.textfield.TextInputEditText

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

        val passwordRating: TextView = findViewById(R.id.paswordRating)
        val passwordInput: TextInputEditText = findViewById(R.id.passwordInput)
        val generateButton: Button = findViewById(R.id.GenerateButton)

        passwordInput.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}


            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                var text = ""
                when (RatePassword(passwordInput.text.toString())){
                    0 -> text = "Слабейший пароль!!!"
                    1 -> text = "Слабый пароль"
                    2 -> text = "Средний пароль"
                    3 -> text = "Неплохой пароль"
                    4 -> text = "Невероятный пароль"
                }

                passwordRating.text = text
            }

            override fun afterTextChanged(s: Editable?) {}
        })
    }

    fun RatePassword(password: String): Int {
        var lowercaseSymbols = 0
        var uppercaseSymbols = 0
        var specialSymbols = 0

        for (char in password) {
            // special symbol
            if (!char.isLetter()) {
                specialSymbols++
                continue
            }

            // check lowercase
            if (char.lowercaseChar() == char) {
                lowercaseSymbols++
            }

            // check uppercase
            if (char.uppercaseChar() == char) {
                uppercaseSymbols++
            }
        }

        // overall rating
        var rating = 0
        if (uppercaseSymbols >= 3) {
            rating++
        }
        if (lowercaseSymbols >= 3) {
            rating++
        }
        if (specialSymbols >= 2) {
            rating++
        }
        if (password.length >= 8){
            rating++
        }

        return rating
    }
}