package com.example.pz_3
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // ==========================================
        // Рівень 1: Сума двох чисел
        // ==========================================
        val etNum1 = findViewById<EditText>(R.id.etNum1)
        val etNum2 = findViewById<EditText>(R.id.etNum2)
        val btnSum = findViewById<Button>(R.id.btnSum)
        val tvResult1 = findViewById<TextView>(R.id.tvResult1)

        btnSum.setOnClickListener {

            val num1 = etNum1.text.toString().toDoubleOrNull() ?: 0.0
            val num2 = etNum2.text.toString().toDoubleOrNull() ?: 0.0
            val sum = num1 + num2
            tvResult1.text = "Результат: $sum"
        }

        // ==========================================
        // Рівень 2: Гра «Вгадай число»
        // ==========================================
        val etGuess = findViewById<EditText>(R.id.etGuess)
        val btnGuess = findViewById<Button>(R.id.btnGuess)
        val tvResult2 = findViewById<TextView>(R.id.tvResult2)


        var targetNumber = (1..100).random()

        btnGuess.setOnClickListener {
            val guess = etGuess.text.toString().toIntOrNull()

            if (guess == null) {
                tvResult2.text = "Підказка: Введіть число!"
                return@setOnClickListener
            }

            when {
                guess == targetNumber -> {
                    tvResult2.text = "Підказка: Вітаємо! Ви вгадали число $targetNumber. Загадано нове!"
                    targetNumber = (1..100).random()
                    etGuess.text.clear()
                }
                guess < targetNumber -> tvResult2.text = "Підказка: Моє число більше"
                guess > targetNumber -> tvResult2.text = "Підказка: Моє число менше"
            }
        }

        // ==========================================
        // Рівень 3: Підрахунок слів у файлі
        // ==========================================
        val btnCountWords = findViewById<Button>(R.id.btnCountWords)
        val tvResult3 = findViewById<TextView>(R.id.tvResult3)

        btnCountWords.setOnClickListener {
            try {
                val text = assets.open("text.txt").bufferedReader().use { it.readText() }
                val wordCount = text.trim().split("\\s+".toRegex()).filter { it.isNotEmpty() }.size
                tvResult3.text = "Результат: Кількість слів у файлі — $wordCount"
            } catch (e: Exception) {
                tvResult3.text = "Результат: Помилка! Створіть файл text.txt в папці assets"
            }
        }

        // ==========================================
        // Рівень 4: Римські числа в арабські
        // ==========================================
        val etRoman = findViewById<EditText>(R.id.etRoman)
        val btnConvert = findViewById<Button>(R.id.btnConvert)
        val tvResult4 = findViewById<TextView>(R.id.tvResult4)

        btnConvert.setOnClickListener {
            val romanString = etRoman.text.toString().uppercase().trim()


            val romanRegex = "^M{0,4}(CM|CD|D?C{0,3})(XC|XL|L?X{0,3})(IX|IV|V?I{0,3})$".toRegex()

            if (romanString.isEmpty()) {
                tvResult4.text = "Результат: Введіть римське число"
                return@setOnClickListener
            }


            if (!romanString.matches(romanRegex)) {
                tvResult4.text = "Результат: Некоректне римське число!"
                return@setOnClickListener
            }

            val arabicResult = romanToInt(romanString)
            tvResult4.text = "Результат: $arabicResult"
        }
    }


    private fun romanToInt(s: String): Int {
        val romanMap: Map<Char, Int> = mapOf(
            'I' to 1, 'V' to 5, 'X' to 10, 'L' to 50,
            'C' to 100, 'D' to 500, 'M' to 1000
        )

        var result = 0
        for (i in s.indices) {
            val current = romanMap[s[i]] ?: 0
            val next = if (i + 1 < s.length) romanMap[s[i + 1]] ?: 0 else 0

            if (current < next) {
                result -= current
            } else {
                result += current
            }
        }
        return result
    }
}