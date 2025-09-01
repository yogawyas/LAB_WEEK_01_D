package com.example.lab_week_01_d

import android.os.Build
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Ambil view
        val nameDisplay = findViewById<TextView>(R.id.name_display)
        val studentDisplay = findViewById<TextView>(R.id.student_display)
        val nameInput = findViewById<TextInputEditText>(R.id.name_input)
        val studentInput = findViewById<TextInputEditText>(R.id.student_input)
        val buttonSubmit = findViewById<Button>(R.id.name_submit)

        // Student number hidden dulu
        studentDisplay.visibility = View.GONE

        buttonSubmit.setOnClickListener {
            val name = nameInput.text.toString().trim()
            val student = studentInput.text.toString().trim()

            // Validasi nama
            if (name.isEmpty()) {
                nameDisplay.text = getString(R.string.name_empty)
            } else {
                nameDisplay.text = getString(R.string.name_greet) + " " + name
            }

            // Validasi student number
            if (student.isEmpty()) {
                Toast.makeText(this, getString(R.string.name_empty), Toast.LENGTH_SHORT).show()
                studentDisplay.visibility = View.GONE
            } else if (student.length != 11) {
                Toast.makeText(this, getString(R.string.student_error), Toast.LENGTH_SHORT).show()
                studentDisplay.visibility = View.GONE
            } else {
                studentDisplay.visibility = View.VISIBLE
                studentDisplay.text = getString(R.string.student_greet) + " " + student
            }
        }
    }
}
