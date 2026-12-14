
package com.example.pluto_baydella.Home.pertemuan_10

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.pluto_baydella.R
import com.example.pluto_baydella.databinding.ActivityWidgetBinding
import com.google.android.material.chip.Chip

class WidgetActivity : AppCompatActivity() {

    private lateinit var binding: ActivityWidgetBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityWidgetBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Toolbar + tombol kembali
        binding.toolbar.setNavigationIcon(R.drawable.ic_back)
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }

        // Deteksi Chip yang dipilih
        binding.chipGroupFilter.setOnCheckedStateChangeListener {
                group, checkedIds ->

            val selectedChipId = checkedIds.firstOrNull()

            if (selectedChipId != null) {
                val chip = group.findViewById<Chip>(selectedChipId)

                Toast.makeText(
                    this,
                    "Filter: ${chip.text}",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}
