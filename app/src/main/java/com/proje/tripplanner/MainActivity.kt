package com.proje.tripplanner

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.util.Log
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.gson.Gson  // İSTER: Gradle üzerinden 3rd party kütüphane kullanımı
// Retrofit ve Gson kütüphaneleri API işlemleri ve JSON veri dönüşümleri için kullanılmaktadır.
import com.google.gson.reflect.TypeToken
import com.proje.tripplanner.network.RetrofitClient
import com.proje.tripplanner.network.WeatherResponse
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    private lateinit var adapter: TripAdapter
    // İSTER: Dinamik veri yapisi kullanimi
    // Geziler mutable liste icerisinde tutuluyor.
    private val tripList =
        mutableListOf<Trip>()

    // OpenWeather API anahtari
    private val apiKey =
        "f7aabbd1b3787040593e9460b6abe2a2"

    // İSTER: Activity'ler arasr veri aktarimi
// AddTripActivity ekranindan gelen veriler burada alinmaktadır.
    private val addTripLauncher =
        registerForActivityResult(
            ActivityResultContracts.StartActivityForResult()
        ) { result ->

            if (result.resultCode == RESULT_OK) {

                val data = result.data

                val title =
                    data?.getStringExtra("title") ?: ""

                val location =
                    data?.getStringExtra("location") ?: ""

                val date =
                    data?.getStringExtra("date") ?: ""

                val note =
                    data?.getStringExtra("note") ?: ""

                // İSTER: Servisten veri alma
                // OpenWeather API kullanilarak sehir bazli hava durumu aliniyor.
                getWeather(location) { temp ->

                    val newTrip = Trip(
                        title = title,
                        location = location,
                        date = date,
                        note = note,
                        weather = temp
                    )

                    // Yeni gezi listeye ekleniyor
                    tripList.add(newTrip)

                    // Veri kaydediliyor
                    saveData()

                    // RecyclerView guncelleniyor
                    adapter.notifyItemInserted(
                        tripList.size - 1
                    )
                }
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        // İSTER: Bildirim sistemi kullanimi
        if (
            Build.VERSION.SDK_INT >=
            Build.VERSION_CODES.TIRAMISU
        ) {

            if (
                ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.POST_NOTIFICATIONS
                ) != PackageManager.PERMISSION_GRANTED
            ) {

                ActivityCompat.requestPermissions(
                    this,
                    arrayOf(
                        Manifest.permission.POST_NOTIFICATIONS
                    ),
                    1
                )
            }
        }

        // İSTER: RecyclerView kullanimi
        // Geziler liste halinde gosterilmektedir.
        val recyclerView =
            findViewById<RecyclerView>(
                R.id.recyclerViewTrips
            )

        // FloatingActionButton kullanimi
        val fab =
            findViewById<FloatingActionButton>(
                R.id.fabAdd
            )

        // MaterialButton kullanimi
        val btnProfile =
            findViewById<MaterialButton>(
                R.id.btnProfile
            )

        // Kayitli veriler yukleniyor
        loadData()

        adapter = TripAdapter(tripList)

        recyclerView.layoutManager =
            LinearLayoutManager(this)

        recyclerView.adapter =
            adapter

        // Yeni gezi ekleme ekrani
        fab.setOnClickListener {

            val intent =
                Intent(
                    this,
                    AddTripActivity::class.java
                )

            addTripLauncher.launch(intent)
        }

        // Profil ekranina gecis
        btnProfile.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    ProfileActivity::class.java
                )
            )
        }
    }

    // İSTER: Servisten veri alma
// Retrofit kullanilarak OpenWeather API'den veri cekilmektedir.
    private fun getWeather(
        city: String,
        callback: (String) -> Unit
    ) {

        RetrofitClient.api
            .getWeather(city, apiKey)
            .enqueue(object : Callback<WeatherResponse> {

                override fun onResponse(
                    call: Call<WeatherResponse>,
                    response: Response<WeatherResponse>
                ) {

                    if (
                        response.isSuccessful &&
                        response.body() != null
                    ) {

                        val temp =
                            response.body()!!.main.temp

                        callback(
                            "☀️ ${temp.toInt()}°C"
                        )
                    }
                }

                override fun onFailure(
                    call: Call<WeatherResponse>,
                    t: Throwable
                ) {

                    Log.e(
                        "API_ERROR",
                        t.message.toString()
                    )
                }
            })
    }

    // İSTER: Yerel cihazda veri depolama
// SharedPreferences kullanilarak gezi verileri saklanmaktadır.
    private fun saveData() {

        val userPref =
            getSharedPreferences(
                "userData",
                MODE_PRIVATE
            )

        val currentEmail =
            userPref.getString(
                "email",
                "default"
            )

        // İSTER: Çok kullanicili veri sistemi
        // Her kullaniciya ozel gezi verisi tutulmaktadir.
        val sharedPref =
            getSharedPreferences(
                "tripData_$currentEmail",
                MODE_PRIVATE
            )

        val editor =
            sharedPref.edit()

        val json =
            Gson().toJson(tripList)

        editor.putString(
            "trips",
            json
        )

        editor.apply()
    }

    // İSTER: Yerel cihazdan veri okuma
// Kaydedilen geziler uygulama acildiginda tekrar yuklenmektedir.
    private fun loadData() {

        val userPref =
            getSharedPreferences(
                "userData",
                MODE_PRIVATE
            )

        val currentEmail =
            userPref.getString(
                "email",
                "default"
            )

        val sharedPref =
            getSharedPreferences(
                "tripData_$currentEmail",
                MODE_PRIVATE
            )

        val json =
            sharedPref.getString(
                "trips",
                null
            )

        if (json != null) {

            val type =
                object :
                    TypeToken<MutableList<Trip>>() {}
                    .type

            val savedList:
                    MutableList<Trip> =
                Gson().fromJson(json, type)

            tripList.clear()

            tripList.addAll(savedList)
        }
    }


}
