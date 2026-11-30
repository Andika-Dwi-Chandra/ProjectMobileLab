package com.example.andika_3tia.Buku

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.andika_3tia.R
import com.example.andika_3tia.data.api.RetrofitClient
import com.example.andika_3tia.databinding.ActivityBukuFormBinding
import kotlinx.coroutines.launch

class BukuFormActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityBukuFormBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val isEdit = intent.hasExtra("id")
        val bukuId = intent.getLongExtra("id", 0L)

        binding.toolbar.title = if (isEdit) "Edit Buku" else "Tambah Buku"
        // Memakai @drawable/ic_arrow_back yang sudah ada di repo kamu
        binding.toolbar.setNavigationIcon(R.drawable.ic_arrow_back)
        binding.toolbar.setNavigationOnClickListener { finish() }

        binding.btnSaveBuku.text = if (isEdit) "Update" else "Simpan"

        if (isEdit) {
            binding.etJudul.setText(intent.getStringExtra("judul"))
            binding.etPenulis.setText(intent.getStringExtra("penulis"))
        }

        binding.btnSaveBuku.setOnClickListener {
            val judul = binding.etJudul.text.toString().trim()
            val penulis = binding.etPenulis.text.toString().trim()

            if (judul.isBlank() || penulis.isBlank()) {
                Toast.makeText(this, "Isi judul dan penulis", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val data = mapOf("judul" to judul, "penulis" to penulis)
            binding.btnSaveBuku.isEnabled = false

            lifecycleScope.launch {
                try {
                    val api = RetrofitClient.service
                    val response = if (isEdit) {
                        api.editBuku(RetrofitClient.API_KEY, "eq.$bukuId", data)
                    } else {
                        api.addBuku(RetrofitClient.API_KEY, data)
                    }

                    if (response.isSuccessful) {
                        finish()
                    } else {
                        Toast.makeText(
                            this@BukuFormActivity,
                            "Gagal: ${response.code()}",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                } catch (e: Exception) {
                    Toast.makeText(
                        this@BukuFormActivity,
                        "Koneksi gagal",
                        Toast.LENGTH_SHORT
                    ).show()
                } finally {
                    binding.btnSaveBuku.isEnabled = true
                }
            }
        }
    }
}