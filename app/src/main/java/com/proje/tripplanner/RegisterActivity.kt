package com.proje.tripplanner

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_register)

        // İsim
        val name =
            findViewById<TextInputEditText>(
                R.id.editName
            )

        // Email
        val email =
            findViewById<TextInputEditText>(
                R.id.editEmail
            )

        // Şifre
        val password =
            findViewById<TextInputEditText>(
                R.id.editPassword
            )

        // Kayıt Butonu
        val btnRegister =
            findViewById<MaterialButton>(
                R.id.btnRegister
            )

        btnRegister.setOnClickListener {

            val nameText =
                name.text.toString().trim()

            val emailText =
                email.text.toString().trim()

            val passwordText =
                password.text.toString().trim()

            // Alan kontrolü
            if (
                nameText.isNotEmpty() &&
                emailText.isNotEmpty() &&
                passwordText.isNotEmpty()
            ) {

                // SharedPreferences
                val sharedPref =
                    getSharedPreferences(
                        "userData",
                        MODE_PRIVATE
                    )

                // Kullanıcı bilgilerini kaydet
                sharedPref.edit()
                    .putString(
                        "name",
                        nameText
                    )
                    .putString(
                        "email",
                        emailText
                    )
                    .apply()

                Toast.makeText(
                    this,
                    "Kayıt başarılı. Giriş yapabilirsiniz.",
                    Toast.LENGTH_LONG
                ).show()

                // Login ekranına geç
                val intent =
                    Intent(
                        this,
                        LoginActivity::class.java
                    )

                // Maili login ekranına gönder
                intent.putExtra(
                    "email",
                    emailText
                )

                startActivity(intent)

                finish()

            } else {

                Toast.makeText(
                    this,
                    "Tüm alanları doldurun",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}