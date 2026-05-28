package com.proje.tripplanner

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class EditProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_edit_profile)

        val editName =
            findViewById<TextInputEditText>(
                R.id.editName
            )

        val editEmail =
            findViewById<TextInputEditText>(
                R.id.editEmail
            )

        val buttonSave =
            findViewById<MaterialButton>(
                R.id.buttonSave
            )

        val sharedPref =
            getSharedPreferences(
                "userData",
                MODE_PRIVATE
            )

        // mevcut bilgileri göster
        editName.setText(
            sharedPref.getString(
                "name",
                ""
            )
        )

        editEmail.setText(
            sharedPref.getString(
                "email",
                ""
            )
        )

        buttonSave.setOnClickListener {

            val newName =
                editName.text.toString()

            val newEmail =
                editEmail.text.toString()

            sharedPref.edit()
                .putString(
                    "name",
                    newName
                )
                .putString(
                    "email",
                    newEmail
                )
                .apply()

            Toast.makeText(
                this,
                "Profil güncellendi",
                Toast.LENGTH_SHORT
            ).show()

            finish()
        }
    }
}