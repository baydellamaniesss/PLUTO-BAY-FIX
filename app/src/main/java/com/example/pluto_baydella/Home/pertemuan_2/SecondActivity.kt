
package com.example.pluto_baydella.Home.pertemuan_2

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.pluto_baydella.R

class SecondActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        // Inisialisasi komponen
        val inputNama: EditText = findViewById(R.id.inputNama)
        val btnSubmit: Button = findViewById(R.id.btnSubmit)

        // Event Listener tombol Submit
        btnSubmit.setOnClickListener {

            // Mengambil nilai dari EditText
            val nama = inputNama.text.toString().trim()

            if (nama.isEmpty()) {
                Toast.makeText(
                    this,
                    "Nama tidak boleh kosong!",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                // Menampilkan informasi pada Logcat
                Log.e(
                    "Klik btnSubmit",
                    "Tombol berhasil ditekan. Isi dari inputNama = $nama"
                )

                // Menampilkan Toast
                Toast.makeText(
                    this,
                    "Halo, $nama! Data berhasil dimasukkan.",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}
