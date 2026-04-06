package com.example.mobiletugas3

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.activity.enableEdgeToEdge

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_profile)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.profileMain)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val userData = intent.getParcelableExtra<UserData>("USER_DATA")

        userData?.let {
            findViewById<TextView>(R.id.tvNama).text         = it.nama
            findViewById<TextView>(R.id.tvNim).text          = it.nim
            findViewById<TextView>(R.id.tvProdi).text        = it.prodi
            findViewById<TextView>(R.id.tvJenisKelamin).text = it.jenisKelamin
            findViewById<TextView>(R.id.tvHobi).text         = it.hobi
        }

        findViewById<Button>(R.id.btnKembali).setOnClickListener {
            finish()
        }
    }
}