package com.proje.tripplanner

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.Intent
import android.graphics.Paint
import android.os.Build
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.recyclerview.widget.RecyclerView
import com.google.gson.Gson
import com.proje.tripplanner.databinding.ItemTripBinding

// ISTER: RecyclerView kullanimi
// Geziler dinamik liste seklinde kullaniciya gosteriliyor
class TripAdapter(
    private val tripList: MutableList<Trip>
) : RecyclerView.Adapter<TripAdapter.TripViewHolder>() {

    class TripViewHolder(
        val binding: ItemTripBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): TripViewHolder {

        val binding =
            ItemTripBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )

        return TripViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: TripViewHolder,
        position: Int
    ) {

        val trip = tripList[position]

        // Gezi bilgileri ekrana yazdırılıyor
        holder.binding.textTitle.text =
            trip.title

        holder.binding.textLocation.text =
            trip.location

        holder.binding.textDate.text =
            trip.date

        holder.binding.textTemp.text =
            trip.weather

        // FAVORI DURUMU
        if (trip.isFavorite) {

            holder.binding.btnFavorite.text =
                "⭐ Favori"

        } else {

            holder.binding.btnFavorite.text =
                "☆ Favori"
        }

        // TAMAMLANDI DURUMU
        if (trip.isCompleted) {

            holder.binding.btnCompleted.text =
                "✅ Tamamlandı"

            holder.binding.textTitle.paintFlags =
                holder.binding.textTitle.paintFlags or
                        Paint.STRIKE_THRU_TEXT_FLAG

        } else {

            holder.binding.btnCompleted.text =
                "✔ Tamamla"

            holder.binding.textTitle.paintFlags =
                Paint.ANTI_ALIAS_FLAG
        }

        // ISTER: UI elemanlari kullanimi
        // MaterialButton kullanilarak favori islemi yapiliyor.
        holder.binding.btnFavorite.setOnClickListener {

            trip.isFavorite =
                !trip.isFavorite

            saveData(holder)

            notifyItemChanged(position)
        }

        // İSTER: Kullanıcı etkileşimli UI elemanları kullanımı
        // MaterialButton kullanilarak tamamlandi islemi yapiliyr
        holder.binding.btnCompleted.setOnClickListener {

            trip.isCompleted =
                !trip.isCompleted

            saveData(holder)

            // ISTER: Bildirim sistemi
            // Gezi bitisi kullaniciya anlik bildirim gidiyor.
            if (trip.isCompleted) {

                showNotification(
                    holder,
                    trip.title
                )
            }

            notifyItemChanged(position)
        }

        // Detay ekrani
        holder.itemView.setOnClickListener {

            // ISTER: Ekranlar arasi veri aktarma
            // Intent kullanilarak gezi detay bilgileri baska activity'ye gidiyor
            val intent =
                Intent(
                    holder.itemView.context,
                    TripDetailActivity::class.java
                )

            intent.putExtra(
                "title",
                trip.title
            )

            intent.putExtra(
                "location",
                trip.location
            )

            intent.putExtra(
                "date",
                trip.date
            )

            intent.putExtra(
                "note",
                trip.note
            )

            intent.putExtra(
                "temp",
                trip.weather
            )

            holder.itemView.context
                .startActivity(intent)
        }

        // Uzun basinca gezi silme islemi
        holder.itemView.setOnLongClickListener {

            tripList.removeAt(position)

            saveData(holder)

            notifyItemRemoved(position)

            true
        }
    }

    override fun getItemCount(): Int =
        tripList.size

    // İSTER: Yerel cihazda veri depolama
// SharedPreferences kullanilarak kullaniciya ozel gezi verileri saklaniyor.
    private fun saveData(
        holder: TripViewHolder
    ) {

        // Aktif kullanici bilgisi alnmakta
        val userPref =
            holder.itemView.context
                .getSharedPreferences(
                    "userData",
                    Context.MODE_PRIVATE
                )

        val currentEmail =
            userPref.getString(
                "email",
                "default"
            )

        // Her kullanicinin gezi verileri mail adresine ozel tutuluoyr.
        val sharedPref =
            holder.itemView.context
                .getSharedPreferences(
                    "tripData_$currentEmail",
                    Context.MODE_PRIVATE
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

    // İSTER: Bildirim sistemi kullanimi
    private fun showNotification(
        holder: TripViewHolder,
        tripTitle: String
    ) {

        val context =
            holder.itemView.context

        val channelId =
            "trip_channel"

        if (
            Build.VERSION.SDK_INT >=
            Build.VERSION_CODES.O
        ) {

            val channel =
                NotificationChannel(
                    channelId,
                    "Trip Notifications",
                    NotificationManager.IMPORTANCE_HIGH
                )

            val manager =
                context.getSystemService(
                    NotificationManager::class.java
                )

            manager.createNotificationChannel(channel)
        }

        val builder =
            NotificationCompat.Builder(
                context,
                channelId
            )
                .setSmallIcon(
                    android.R.drawable.ic_dialog_info
                )
                .setContentTitle(
                    "Trip Planner"
                )
                .setContentText(
                    "$tripTitle tamamlandı 🎉"
                )
                .setPriority(
                    NotificationCompat.PRIORITY_HIGH
                )
                .setAutoCancel(true)

        if (
            androidx.core.app.ActivityCompat.checkSelfPermission(
                context,
                android.Manifest.permission.POST_NOTIFICATIONS
            ) == android.content.pm.PackageManager.PERMISSION_GRANTED
        ) {

            NotificationManagerCompat
                .from(context)
                .notify(
                    System.currentTimeMillis().toInt(),
                    builder.build()
                )
        }
    }


}
