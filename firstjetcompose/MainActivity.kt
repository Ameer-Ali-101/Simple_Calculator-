
package com.example.Simple_Calcultor_Jetpack_Compose


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.firstjetcompose.ui.theme.FirstJetcomposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // enableEdgeToEdge() // You can disable this for a simpler layout
        setContent {
            FirstJetcomposeTheme {
                CalculatorApp()
            }
        }
    }
}

@Composable
fun CalculatorApp() {
    var input by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }

    // Main layout container
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Display for input and result
        Text(
            text = "Input: $input",
            fontSize = 24.sp,
            modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
        )
        Text(
            text = "Result: $result",
            fontSize = 32.sp,
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)
        )

        // Row of number and operator buttons
        val buttonModifier = Modifier.weight(1f)
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            CalculatorButton(text = "7", onClick = { input += "7" }, modifier = buttonModifier)
            CalculatorButton(text = "8", onClick = { input += "8" }, modifier = buttonModifier)
            CalculatorButton(text = "9", onClick = { input += "9" }, modifier = buttonModifier)
            CalculatorButton(text = "/", onClick = { input += "/" }, modifier = buttonModifier)
        }
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            CalculatorButton(text = "4", onClick = { input += "4" }, modifier = buttonModifier)
            CalculatorButton(text = "5", onClick = { input += "5" }, modifier = buttonModifier)
            CalculatorButton(text = "6", onClick = { input += "6" }, modifier = buttonModifier)
            CalculatorButton(text = "*", onClick = { input += "*" }, modifier = buttonModifier)
        }
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            CalculatorButton(text = "1", onClick = { input += "1" }, modifier = buttonModifier)
            CalculatorButton(text = "2", onClick = { input += "2" }, modifier = buttonModifier)
            CalculatorButton(text = "3", onClick = { input += "3" }, modifier = buttonModifier)
            CalculatorButton(text = "-", onClick = { input += "-" }, modifier = buttonModifier)

        }
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            CalculatorButton(text = "0", onClick = { input += "0" }, modifier = buttonModifier)
            CalculatorButton(text = "C", onClick = {
                input = ""
                result = ""
            }, modifier = buttonModifier)
            CalculatorButton(text = "=", onClick = {
                try {
                    result = evaluateExpression(input)
                } catch (e: Exception) {
                    result = "Error"
                }
            }, modifier = buttonModifier)
            CalculatorButton(text = "+", onClick = { input += "+" }, modifier = buttonModifier)
        }
    }
}

@Composable
fun CalculatorButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Button(
        onClick = onClick,
        modifier = modifier.padding(4.dp),
        colors = ButtonDefaults.buttonColors()
    ) {
        Text(text, fontSize = 24.sp)
    }
}

// A simple expression evaluator (for basic cases)
fun evaluateExpression(expression: String): String {
    // This is a very basic evaluator. For a real app, use a dedicated library.
    // It finds the first operator and performs the calculation.
    return try {
        val numbers = expression.split(Regex("[+\\-*/]")).map { it.toDouble() }
        val operator = expression.find { it in "+-*/" }
        if (numbers.size != 2 || operator == null) return "Error"

        val (num1, num2) = numbers
        val res = when (operator) {
            '+' -> num1 + num2
            '-' -> num1 - num2
            '*' -> num1 * num2
            '/' -> if (num2 != 0.0) num1 / num2 else Double.NaN
            else -> Double.NaN
        }

        if (res.isNaN()) "Error" else res.toString()
    } catch (e: Exception) {
        "Error"
    }
}


@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    FirstJetcomposeTheme {
        CalculatorApp()
    }
}





/*
package com.example.firstjetcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.firstjetcompose.ui.theme.FirstJetcomposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FirstJetcomposeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "kalhora",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "AoA $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    FirstJetcomposeTheme {
        Greeting("kalhora")
    }
}

 */