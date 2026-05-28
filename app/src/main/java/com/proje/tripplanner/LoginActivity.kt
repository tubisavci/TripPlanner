package com.proje.tripplanner

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_login)

        val email =
            findViewById<TextInputEditText>(
                R.id.editEmail
            )

        val savedEmail =
            intent.getStringExtra("email")

        email.setText(savedEmail)

        val password =
            findViewById<TextInputEditText>(
                R.id.editPassword
            )

        val btnLogin =
            findViewById<MaterialButton>(
                R.id.btnLogin
            )

        val textRegister =
            findViewById<TextView>(
                R.id.textRegister
            )

        // Giriş kısmı
        btnLogin.setOnClickListener {

            val emailText =
                email.text.toString().trim()

            val passwordText =
                password.text.toString().trim()

            if (
                emailText.isNotEmpty() &&
                passwordText.isNotEmpty()
            ) {

                // SharedPreferences
                val sharedPref =
                    getSharedPreferences(
                        "userData",
                        MODE_PRIVATE
                    )

                val editor =
                    sharedPref.edit()

                // Kullanıcı bilgilerini kaydet
                editor.putString(
                    "name",
                    "Kullanıcı"
                )

                editor.putString(
                    "email",
                    emailText
                )

                editor.apply()

                Toast.makeText(
                    this,
                    "Giriş başarılı",
                    Toast.LENGTH_SHORT
                ).show()

                startActivity(
                    Intent(
                        this,
                        MainActivity::class.java
                    )
                )

                finish()

            } else {

                Toast.makeText(
                    this,
                    "Bilgileri doldurun",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        // Kayıt olma kısmı
        textRegister.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    RegisterActivity::class.java
                )
            )
        }
    }
}