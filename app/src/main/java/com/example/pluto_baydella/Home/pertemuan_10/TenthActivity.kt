
package com.example.pluto_baydella.Home.pertemuan_10

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.pluto_baydella.R
import com.example.pluto_baydella.databinding.ActivityTenthBinding
import com.example.pluto_baydella.Message.MessageFragment

class TenthActivity : AppCompatActivity() {

    private lateinit var binding: ActivityTenthBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityTenthBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(
                    R.id.messageFragmentContainer,
                    MessageFragment()
                )
                .commit()
        }
    }
}
