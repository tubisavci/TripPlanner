package com.proje.tripplanner

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class ProfileActivity : AppCompatActivity() {

    private lateinit var textUserName: TextView
    private lateinit var textEmail: TextView

    private lateinit var textTripCount: TextView
    private lateinit var textFavoriteCount: TextView

    private lateinit var buttonEditProfile: MaterialButton
    private lateinit var buttonLogout: MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_profile)

        // İSTER: Farklı UI bileşenleri kullanımı
        // TextView ve MaterialButton bileşenleri kullanılmaktadır.

        textUserName =
            findViewById(R.id.textUserName)

        textEmail =
            findViewById(R.id.textEmail)

        textTripCount =
            findViewById(R.id.textTripCount)

        textFavoriteCount =
            findViewById(R.id.textFavoriteCount)

        buttonEditProfile =
            findViewById(R.id.buttonEditProfile)

        buttonLogout =
            findViewById(R.id.buttonLogout)

        // İSTER: Yerel cihazda veri depolama
        // SharedPreferences üzerinden kullanıcı bilgileri alınmaktadır.
        val sharedPref =
            getSharedPreferences(
                "userData",
                MODE_PRIVATE
            )

        val savedEmail =
            sharedPref.getString(
                "email",
                "email@gmail.com"
            )

        // Uygulama adı ekrana yazdırılıyor
        textUserName.text =
            "Trip Planner"

        // Kullanıcı mail bilgisi ekrana yazdırılıyor
        textEmail.text =
            savedEmail

        // İSTER: Çok kullanıcılı veri sistemi
        // Her kullanıcıya özel gezi verileri mail adresine göre alınmaktadır.
        val currentEmail =
            sharedPref.getString(
                "email",
                "default"
            )

        val tripSharedPref =
            getSharedPreferences(
                "tripData_$currentEmail",
                MODE_PRIVATE
            )

        val json =
            tripSharedPref.getString(
                "trips",
                null
            )

        if (json != null) {

            val type =
                object :
                    TypeToken<MutableList<Trip>>() {}
                    .type

            val tripList:
                    MutableList<Trip> =
                Gson().fromJson(json, type)

            // İSTER: Dinamik veri analizi
            // Tamamlanan geziler hesaplanmaktadır.
            val completedCount =
                tripList.count {
                    it.isCompleted
                }

            // İSTER: Dinamik veri analizi
            // Favori geziler hesaplanmaktadır.
            val favoriteCount =
                tripList.count {
                    it.isFavorite
                }

            // İstatistikler ekrana yazdırılıyor
            textTripCount.text =
                completedCount.toString()

            textFavoriteCount.text =
                favoriteCount.toString()
        }

        // İSTER: Activity geçişleri
        // Kullanıcı profil düzenleme ekranına yönlendirilmektedir.
        buttonEditProfile.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    EditProfileActivity::class.java
                )
            )
        }

        // Çıkış yapma işlemi
        buttonLogout.setOnClickListener {

            // Kullanıcı giriş ekranına yönlendiriliyor
            startActivity(
                Intent(
                    this,
                    LoginActivity::class.java
                )
            )

            finish()
        }
    }

}
