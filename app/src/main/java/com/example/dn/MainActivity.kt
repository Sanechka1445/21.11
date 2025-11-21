package com.example.dn

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import kotlin.random.Random

class MainActivity : AppCompatActivity() {
    private var valueRandom = Random.nextInt(from = 1, until = 100)
    private var popitka = 5

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }

    fun BtnClick(view: View) {
        val text = findViewById<TextView>(R.id.editTextNumber)
        val info = findViewById<TextView>(R.id.textView)
        val button1 = findViewById<Button>(R.id.button)
        val buttonReset = findViewById<Button>(R.id.button2)

        if (text.text.isEmpty() || text.text.toString().toInt() > 100) {
            Toast.makeText(applicationContext, "Неверная информация!", Toast.LENGTH_SHORT).show()
        } else {
            if (popitka != 1) {
                popitka -= 1
                val number = text.text.toString().toInt()
                when {
                    number < valueRandom -> {
                        info.text = "Ваше число меньше загаданного"
                    }
                    number > valueRandom -> {
                        info.text = "Ваше число больше загаданного"
                    }
                    number == valueRandom -> {
                        info.text = "Вы победили!"
                        button1.isEnabled = false
                        buttonReset.isEnabled = true
                    }
                }
            } else {
                info.text = "Вы проиграли! Загаданное число: $valueRandom"
                button1.isEnabled = false
                buttonReset.isEnabled = true
            }
        }
    }

    fun BtnClickReset(view: View) {
        val button1 = findViewById<Button>(R.id.button)
        button1.isEnabled = true
        val info = findViewById<TextView>(R.id.textView)
        info.text = "Угадай число"
        valueRandom = Random.nextInt(from = 1, until = 100)
        popitka = 5
        val buttonReset = findViewById<Button>(R.id.button2)
        buttonReset.isEnabled = false
    }
}
