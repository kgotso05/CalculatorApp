package com.example.calculatorapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import java.text.DecimalFormat

class MainActivity : AppCompatActivity() {

    private lateinit var tvExpression: TextView
    private lateinit var tvResult: TextView

    private var currentNumber = ""
    private var currentExpression = ""
    private var operator = ""
    private var firstNumber = 0.0
    private var secondNumber = 0.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvExpression = findViewById(R.id.tvExpression)
        tvResult = findViewById(R.id.tvResult)

        initializeButtons()
    }

    private fun initializeButtons() {
        // Numbers
        val numberButtons = listOf(
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
            R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9
        )

        numberButtons.forEach { id ->
            findViewById<Button>(id).setOnClickListener {
                numberClick(it as Button)
            }
        }

        // Operators
        findViewById<Button>(R.id.btnAdd).setOnClickListener { operatorClick("+") }
        findViewById<Button>(R.id.btnSubtract).setOnClickListener { operatorClick("-") }
        findViewById<Button>(R.id.btnMultiply).setOnClickListener { operatorClick("×") }
        findViewById<Button>(R.id.btnDivide).setOnClickListener { operatorClick("÷") }
        findViewById<Button>(R.id.btnPercent).setOnClickListener { operatorClick("%") }

        // Special buttons
        findViewById<Button>(R.id.btnEquals).setOnClickListener { calculateResult() }
        findViewById<Button>(R.id.btnClear).setOnClickListener { clearAll() }
        findViewById<Button>(R.id.btnDelete).setOnClickListener { deleteLast() }
        findViewById<Button>(R.id.btnDot).setOnClickListener { addDecimal() }
    }

    private fun numberClick(button: Button) {
        currentNumber += button.text
        currentExpression += button.text
        updateDisplay()
    }

    private fun operatorClick(op: String) {
        if (currentNumber.isNotEmpty()) {
            if (operator.isNotEmpty()) {
                calculateResult()
            }
            operator = op
            firstNumber = currentNumber.toDouble()
            currentExpression += " $op "
            currentNumber = ""
            updateDisplay()
        }
    }

    private fun calculateResult() {
        if (currentNumber.isNotEmpty() && operator.isNotEmpty()) {
            secondNumber = currentNumber.toDouble()
            var result = 0.0

            when (operator) {
                "+" -> result = firstNumber + secondNumber
                "-" -> result = firstNumber - secondNumber
                "×" -> result = firstNumber * secondNumber
                "÷" -> {
                    if (secondNumber != 0.0) {
                        result = firstNumber / secondNumber
                    } else {
                        tvResult.text = "Error: Division by zero"
                        clearAll()
                        return
                    }
                }
                "%" -> result = firstNumber % secondNumber
            }

            val formatter = DecimalFormat("#.########")
            val formattedResult = formatter.format(result)

            tvResult.text = formattedResult
            currentNumber = formattedResult
            currentExpression = ""
            operator = ""
            firstNumber = 0.0
            secondNumber = 0.0
        }
    }

    private fun clearAll() {
        currentNumber = ""
        currentExpression = ""
        operator = ""
        firstNumber = 0.0
        secondNumber = 0.0
        tvExpression.text = ""
        tvResult.text = "0"
    }

    private fun deleteLast() {
        if (currentNumber.isNotEmpty()) {
            currentNumber = currentNumber.dropLast(1)
            currentExpression = if (currentExpression.isNotEmpty()) {
                currentExpression.dropLast(1)
            } else {
                ""
            }
            updateDisplay()

            if (currentNumber.isEmpty()) {
                tvResult.text = "0"
            }
        }
    }

    private fun addDecimal() {
        if (!currentNumber.contains(".")) {
            if (currentNumber.isEmpty()) {
                currentNumber = "0."
                currentExpression = "0."
            } else {
                currentNumber += "."
                currentExpression += "."
            }
            updateDisplay()
        }
    }

    private fun updateDisplay() {
        tvExpression.text = currentExpression
        if (currentNumber.isNotEmpty()) {
            tvResult.text = currentNumber
        }
    }
}