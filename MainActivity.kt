package com.example.myapplication

import android.database.Cursor
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {

    private lateinit var etName: TextInputEditText
    private lateinit var etEmail: TextInputEditText
    private lateinit var etNumber: TextInputEditText
    private lateinit var tvDisplay: TextView
    private lateinit var dbHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        dbHelper = DatabaseHelper(this)

        etName = findViewById(R.id.etName)
        etEmail = findViewById(R.id.etEmail)
        etNumber = findViewById(R.id.etNumber)
        tvDisplay = findViewById(R.id.tvDisplay)

        // SUBMIT (Create)
        findViewById<Button>(R.id.btnSubmit).setOnClickListener {
            val name = etName.text.toString()
            val email = etEmail.text.toString()
            val number = etNumber.text.toString()

            if (name.isNotEmpty() && email.isNotEmpty() && number.isNotEmpty()) {
                val isInserted = dbHelper.insertData(name, email, number)
                if (isInserted) {
                    clearFields()
                    Toast.makeText(this, "Data Saved to SQLite", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(this, "Error Saving Data", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            }
        }

        // VIEW (Read)
        findViewById<Button>(R.id.btnView).setOnClickListener {
            val cursor: Cursor = dbHelper.getAllData()
            if (cursor.count == 0) {
                tvDisplay.text = "No data found"
                return@setOnClickListener
            }

            val buffer = StringBuilder()
            while (cursor.moveToNext()) {
                buffer.append("Name: ${cursor.getString(1)}\n")
                buffer.append("Email: ${cursor.getString(2)}\n")
                buffer.append("Number: ${cursor.getString(3)}\n\n")
            }
            tvDisplay.text = buffer.toString()
            cursor.close()
        }

        // UPDATE
        findViewById<Button>(R.id.btnUpdate).setOnClickListener {
            val name = etName.text.toString()
            val email = etEmail.text.toString()
            val number = etNumber.text.toString()

            if (name.isNotEmpty()) {
                val isUpdated = dbHelper.updateData(name, email, number)
                if (isUpdated) {
                    clearFields()
                    Toast.makeText(this, "Data Updated", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(this, "User not found", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Enter name to update", Toast.LENGTH_SHORT).show()
            }
        }

        // DELETE
        findViewById<Button>(R.id.btnDelete).setOnClickListener {
            val name = etName.text.toString()
            if (name.isNotEmpty()) {
                val deletedRows = dbHelper.deleteData(name)
                if (deletedRows > 0) {
                    clearFields()
                    tvDisplay.text = ""
                    Toast.makeText(this, "Data Deleted", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(this, "User not found", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Enter name to delete", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun clearFields() {
        etName.text?.clear()
        etEmail.text?.clear()
        etNumber.text?.clear()
    }
}
