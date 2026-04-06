package com.example.mobiletugas3

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.activity.enableEdgeToEdge

class MainActivity : AppCompatActivity() {

    private lateinit var etNama: EditText
    private lateinit var etNim: EditText
    private lateinit var spinnerProdi: Spinner
    private lateinit var rbLakiLaki: RadioButton
    private lateinit var rbPerempuan: RadioButton
    private lateinit var cbMembaca: CheckBox
    private lateinit var cbOlahraga: CheckBox
    private lateinit var cbMusik: CheckBox
    private lateinit var cbGaming: CheckBox
    private lateinit var cbMasak: CheckBox
    private lateinit var btnTampilkan: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        etNama       = findViewById(R.id.etNama)
        etNim        = findViewById(R.id.etNim)
        spinnerProdi = findViewById(R.id.spinnerProdi)
        rbLakiLaki   = findViewById(R.id.rbLakiLaki)
        rbPerempuan  = findViewById(R.id.rbPerempuan)
        cbMembaca    = findViewById(R.id.cbMembaca)
        cbOlahraga   = findViewById(R.id.cbOlahraga)
        cbMusik      = findViewById(R.id.cbMusik)
        cbGaming     = findViewById(R.id.cbGaming)
        cbMasak      = findViewById(R.id.cbMasak)
        btnTampilkan = findViewById(R.id.btnTampilkan)

        val prodiList = arrayOf(
            "Pilih Program Studi",
            "S1 Informatika",
            "S1 Sistem Informasi",
            "S1 Teknik Elektro",
            "S1 Teknik Sipil",
            "S1 Teknik Mesin"
        )
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, prodiList)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerProdi.adapter = adapter

        btnTampilkan.setOnClickListener {
            if (validasiInput()) {
                val hobiList = mutableListOf<String>()
                if (cbMembaca.isChecked)  hobiList.add("Membaca")
                if (cbOlahraga.isChecked) hobiList.add("Olahraga")
                if (cbMusik.isChecked)    hobiList.add("Musik")
                if (cbGaming.isChecked)   hobiList.add("Gaming")
                if (cbMasak.isChecked)    hobiList.add("Memasak")

                val jenisKelamin = if (rbLakiLaki.isChecked) "Laki-laki" else "Perempuan"

                val userData = UserData(
                    nama         = etNama.text.toString().trim(),
                    nim          = etNim.text.toString().trim(),
                    prodi        = spinnerProdi.selectedItem.toString(),
                    jenisKelamin = jenisKelamin,
                    hobi         = if (hobiList.isEmpty()) "-" else hobiList.joinToString(", ")
                )

                val intent = Intent(this, ProfileActivity::class.java)
                intent.putExtra("USER_DATA", userData)
                startActivity(intent)
            }
        }
    }

    private fun validasiInput(): Boolean {
        val nama = etNama.text.toString().trim()
        val nim  = etNim.text.toString().trim()

        if (nama.isEmpty()) {
            etNama.error = "Nama tidak boleh kosong!"
            etNama.requestFocus()
            return false
        }
        if (nim.isEmpty()) {
            etNim.error = "NIM tidak boleh kosong!"
            etNim.requestFocus()
            return false
        }
        if (nim.length < 10) {
            etNim.error = "NIM minimal 10 digit!"
            etNim.requestFocus()
            return false
        }
        if (spinnerProdi.selectedItemPosition == 0) {
            Toast.makeText(this, "Pilih Program Studi terlebih dahulu!", Toast.LENGTH_SHORT).show()
            return false
        }
        if (!rbLakiLaki.isChecked && !rbPerempuan.isChecked) {
            Toast.makeText(this, "Pilih Jenis Kelamin terlebih dahulu!", Toast.LENGTH_SHORT).show()
            return false
        }
        return true
    }
}