package com.proje.tripplanner

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class AddTripActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_trip)

        val editTitle = findViewById<EditText>(R.id.editTitle)
        val editLocation = findViewById<EditText>(R.id.editLocation)
        val editDate = findViewById<EditText>(R.id.editDate)
        val editNote = findViewById<EditText>(R.id.editNote)
        val btnSave = findViewById<Button>(R.id.btnSave)

        btnSave.setOnClickListener {

            val title = editTitle.text.toString()
            val location = editLocation.text.toString()
            val date = editDate.text.toString()
            val note = editNote.text.toString()

            val resultIntent = Intent()
            resultIntent.putExtra("title", title)
            resultIntent.putExtra("location", location)
            resultIntent.putExtra("date", date)
            resultIntent.putExtra("note", note)

            setResult(Activity.RESULT_OK, resultIntent)
            finish()
        }
    }
}