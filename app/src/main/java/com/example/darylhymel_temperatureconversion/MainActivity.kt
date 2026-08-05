package com.example.darylhymel_temperatureconversion

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

// Daryl Hymel
// darhym6254
// Performance Assessment: Temperature Conversion App
// 8/4/2026

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        //get the convert button and add a click event handler
        val btnConvert = findViewById<Button>(R.id.btnConvert)
        btnConvert.setOnClickListener {
            val txtTemperature = findViewById<EditText>(R.id.txtTemperature)
            val radFToC = findViewById<RadioButton>(R.id.radFToC)
            val txtResult = findViewById<TextView>(R.id.txtResult)

            //make sure a number was entered before converting
            val enteredTemp = txtTemperature.text.toString().toDoubleOrNull()
            if (enteredTemp == null) {
                Toast.makeText(this, "Please enter a temperature value.",
                    Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }

            if (radFToC.isChecked) {
                //Fahrenheit to Celsius: only convert between -100 and 250
                if (enteredTemp >= -100 && enteredTemp <= 250) {
                    //conversion formula is C = (F - 32) * 5/9
                    val tempInCelsius = (enteredTemp - 32) * 5 / 9
                    //display the result, formatted as 1 decimal place
                    val txtTemp = String.format("%.1f", tempInCelsius)
                    txtResult.text = "$txtTemp °C"
                } else {
                    //Show the user a message that the value is out of range
                    Toast.makeText(this, "Fahrenheit must be between -100 and 250.",
                        Toast.LENGTH_LONG).show()
                }
            } else {
                //Celsius to Fahrenheit: only convert between -75 and 125
                if (enteredTemp >= -75 && enteredTemp <= 125) {
                    //conversion formula is F = (C * 9/5) + 32
                    val tempInFahrenheit = (enteredTemp * 9 / 5) + 32
                    //display the result, formatted as 1 decimal place
                    val txtTemp = String.format("%.1f", tempInFahrenheit)
                    txtResult.text = "$txtTemp °F"
                } else {
                    //Show the user a message that the value is out of range
                    Toast.makeText(this, "Celsius must be between -75 and 125.",
                        Toast.LENGTH_LONG).show()
                }
            }
        }
    }
}
