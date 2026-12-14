
package com.example.pluto_baydella.Home

import android.content.Context.MODE_PRIVATE
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.GridLayoutManager
import com.example.pluto_baydella.AuthActivity
import com.example.pluto_baydella.Home.pertemuan_2.SecondActivity
import com.example.pluto_baydella.Home.pertemuan_3.ThirdActivity
import com.example.pluto_baydella.Home.pertemuan_4.FourthActivity
import com.example.pluto_baydella.Home.pertemuan_5.FifthActivity
import com.example.pluto_baydella.Home.pertemuan_7.SeventhActivity
import com.example.pluto_baydella.Home.pertemuan_10.TenthActivity
import com.example.pluto_baydella.Home.pertemuan_11.EleventhActivity
import com.example.pluto_baydella.Home.pertemuan_13.ThirteenthActivity
import com.example.pluto_baydella.Home.photo.PhotoAdapter
import com.example.pluto_baydella.data.api.CatFactApiClient
import com.example.pluto_baydella.data.api.PhotoApiClient
import com.example.pluto_baydella.databinding.FragmentHomeBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import kotlinx.coroutines.launch
import kotlinx.coroutines.CancellationException

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        (requireActivity() as AppCompatActivity)
            .setSupportActionBar(binding.toolbar)

        (requireActivity() as AppCompatActivity)
            .supportActionBar?.apply {
                title = "Home"
            }

        val sharedPref = requireContext()
            .getSharedPreferences("user_pref", MODE_PRIVATE)

        // PERTEMUAN 2
        binding.btnToSecond.setOnClickListener {
            startActivity(
                Intent(requireContext(), SecondActivity::class.java)
            )
        }

        // PERTEMUAN 3
        binding.btnToThird.setOnClickListener {
            startActivity(
                Intent(requireContext(), ThirdActivity::class.java)
            )
        }
// PERTEMUAN 4
        binding.btnToFourth.setOnClickListener {
            val intent = Intent(requireContext(), FourthActivity::class.java).apply {
                putExtra("name", "Politeknik Caltex Riau")
                putExtra("from", "Rumbai")
                putExtra("age", 25)
            }

            startActivity(intent)
        }
        // PERTEMUAN 5
        binding.btnToFifth.setOnClickListener {
            startActivity(
                Intent(requireContext(), FifthActivity::class.java)
            )
        }

        // PERTEMUAN 7
        binding.btnToSixth.setOnClickListener {
            startActivity(
                Intent(requireContext(), SeventhActivity::class.java)
            )
        }

        // PERTEMUAN 10
        binding.btnToNinth.setOnClickListener {
            startActivity(
                Intent(requireContext(), TenthActivity::class.java)
            )
        }

        // PERTEMUAN 11
        binding.btnToEleventh.setOnClickListener {
            startActivity(
                Intent(requireContext(), EleventhActivity::class.java)
            )
        }

        // PERTEMUAN 14
        binding.btnToThirteenth.setOnClickListener {
            startActivity(
                Intent(requireContext(), ThirteenthActivity::class.java)
            )
        }

        // LOGOUT
        binding.btnLogout.setOnClickListener {
            MaterialAlertDialogBuilder(requireContext())
                .setTitle("Konfirmasi")
                .setMessage("Apakah Anda yakin ingin logout?")
                .setPositiveButton("Ya") { dialog, _ ->

                    sharedPref.edit().clear().apply()

                    val intent = Intent(
                        requireContext(),
                        AuthActivity::class.java
                    )

                    startActivity(intent)
                    requireActivity().finish()

                    dialog.dismiss()
                    Log.e("Info Dialog", "Anda memilih Ya!")
                }
                .setNegativeButton("Batal") { dialog, _ ->
                    dialog.dismiss()
                    Log.e("Info Dialog", "Anda memilih Tidak!")
                }
                .show()
        }

        // REFRESH CAT FACT
        binding.btnRefresh.setOnClickListener {
            loadCatFact()
        }

        // LOAD DATA
        loadCatFact()
        loadPhoto()
    }

    // LOAD CAT FACT
    private fun loadCatFact() {
        viewLifecycleOwner.lifecycleScope.launch {
            try {
                val response = CatFactApiClient.apiService.getCatFact()
                binding.tvCatFact.text = "\"${response.fact}\""

            } catch (e: Exception) {
                Log.e("CAT_FACT_ERROR", "Gagal mengambil fakta kucing", e)
                binding.tvCatFact.text = "Gagal mengambil fakta kucing."
            }
        }
    }

    // LOAD PHOTO
    private fun loadPhoto() {
        viewLifecycleOwner.lifecycleScope.launch {
            try {
                val photos = PhotoApiClient.apiService.getPhotos()

                binding.rvGallery.adapter = PhotoAdapter(photos)
                binding.rvGallery.layoutManager =
                    GridLayoutManager(requireContext(), 2)

            } catch (e: CancellationException) {
                throw e

            } catch (e: Exception) {
                Log.e("PHOTO_ERROR", "Gagal memuat gambar", e)

                if (isAdded) {
                    Toast.makeText(
                        requireContext(),
                        "Gagal memuat gambar: ${e.message}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        }
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
