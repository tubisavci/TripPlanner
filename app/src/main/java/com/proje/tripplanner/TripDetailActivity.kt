package com.proje.tripplanner

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class TripDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_trip_detail)

        val title =
            intent.getStringExtra("title") ?: ""

        val location =
            intent.getStringExtra("location") ?: ""

        val date =
            intent.getStringExtra("date") ?: ""

        val note =
            intent.getStringExtra("note") ?: ""

        val temp =
            intent.getStringExtra("temp") ?: ""

        findViewById<TextView>(R.id.detailTitle).text =
            title

        findViewById<TextView>(R.id.detailLocation).text =
            "📍 $location"

        findViewById<TextView>(R.id.detailDate).text =
            "📅 $date"

        findViewById<TextView>(R.id.detailTemp).text =
            temp

        findViewById<TextView>(R.id.detailNote).text =
            note

        //duraklar
        val stop1 =
            findViewById<TextInputEditText>(
                R.id.editStop1
            )

        val stop2 =
            findViewById<TextInputEditText>(
                R.id.editStop2
            )

        val stop3 =
            findViewById<TextInputEditText>(
                R.id.editStop3
            )

        val btnRoute =
            findViewById<Button>(R.id.btnRoute)

        btnRoute.setOnClickListener {

            val stop1Text =
                stop1.text.toString().trim()

            val stop2Text =
                stop2.text.toString().trim()

            val stop3Text =
                stop3.text.toString().trim()

            //durak listesi
            val stops = mutableListOf<String>()

            if (stop1Text.isNotBlank()) {
                stops.add(stop1Text)
            }

            if (stop2Text.isNotBlank()) {
                stops.add(stop2Text)
            }

            if (stop3Text.isNotBlank()) {
                stops.add(stop3Text)
            }

            //son durak
            val destination =
                stops.lastOrNull() ?: location

            //ara duraklra
            val waypoints =
                if (stops.size > 1) {
                    stops.dropLast(1)
                        .joinToString("|")
                } else {
                    ""
                }

            //google maps url kismi
            val routeUrl =
                "https://www.google.com/maps/dir/?api=1" +
                        "&origin=$location" +
                        "&destination=$destination" +
                        "&waypoints=$waypoints"

            val intent =
                Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse(routeUrl)
                )

            intent.setPackage(
                "com.google.android.apps.maps"
            )

            startActivity(intent)
        }
    }
}