package com.proje.tripplanner

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class RoutePlannerActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_route_planner)

        // İSTER: Farklı UI bileşenleri kullanımı
        // TextInputEditText ve MaterialButton bileşenleri kullanılmaktadır.

        val start =
            findViewById<TextInputEditText>(R.id.editStart)

        val stop1 =
            findViewById<TextInputEditText>(R.id.editStop1)

        val stop2 =
            findViewById<TextInputEditText>(R.id.editStop2)

        val stop3 =
            findViewById<TextInputEditText>(R.id.editStop3)

        val btn =
            findViewById<MaterialButton>(
                R.id.btnCreateRoute
            )

        // İSTER: Harita entegrasyonu
        // Kullanıcı tarafından girilen konumlar ile Google Maps rota sistemi oluşturulmaktadır.
        btn.setOnClickListener {

            val startText =
                start.text.toString()

            val stop1Text =
                stop1.text.toString()

            val stop2Text =
                stop2.text.toString()

            val stop3Text =
                stop3.text.toString()

            // Google Maps rota URL'si oluşturuluyor
            val routeUrl =
                "https://www.google.com/maps/dir/" +
                        "$startText/" +
                        "$stop1Text/" +
                        "$stop2Text/" +
                        "$stop3Text"

            // İSTER: Harita uygulaması kullanımı
            // Intent ile Google Maps uygulaması açılmaktadır.
            val intent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse(routeUrl)
            )

            // Google Maps uygulaması hedefleniyor
            intent.setPackage(
                "com.google.android.apps.maps"
            )

            startActivity(intent)
        }
    }

}
