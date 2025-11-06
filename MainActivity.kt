package com.firstapp.discountcalcbasic

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge

class MainActivity : ComponentActivity() {

    private lateinit var tvOutput: TextView
    private lateinit var tvDiscount: TextView
    private lateinit var etValue: EditText
    private lateinit var etDiscount: EditText
    private lateinit var btnCalculate: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.main_layout) // your XML layout

        // link views with IDs from XML
        tvOutput = findViewById(R.id.tvOutput)
        tvDiscount = findViewById(R.id.tvDiscount)
        etValue = findViewById(R.id.etValue)
        etDiscount = findViewById(R.id.etDiscount)
        btnCalculate = findViewById(R.id.btnCalculate)

        // button click logic
        btnCalculate.setOnClickListener {
            val valueText = etValue.text.toString()
            val discountText = etDiscount.text.toString()

            if (valueText.isNotEmpty() && discountText.isNotEmpty()) {
                val value = valueText.toDouble()
                val discount = discountText.toDouble()

                val discountAmount = value * discount / 100
                val finalPrice = value - discountAmount

                tvDiscount.text = "$discount%"
                tvOutput.text = "$finalPrice"
            } else {
                tvOutput.text = "Please enter both fields"
            }
        }
    }
}