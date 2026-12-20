package com.example.healthiansautofill

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 64, 48, 48)
        }

        val inputData = EditText(this).apply {
            hint = "Yahan Patient Details paste karein (Name, Age, Phone, etc.)"
            minLines = 6
        }

        val btnSave = Button(this).apply {
            text = "Data Save Karein"
            setOnClickListener {
                val prefs = getSharedPreferences("AutoFillData", Context.MODE_PRIVATE)
                prefs.edit().putString("raw_text", inputData.text.toString()).apply()
                Toast.makeText(this@MainActivity, "Data Save Ho Gaya!", Toast.LENGTH_SHORT).show()
            }
        }

        val btnAccessibility = Button(this).apply {
            text = "Accessibility Service On Karein"
            setOnClickListener {
                startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
            }
        }

        layout.addView(inputData)
        layout.addView(btnSave)
        layout.addView(btnAccessibility)
        setContentView(layout)
    }
}
