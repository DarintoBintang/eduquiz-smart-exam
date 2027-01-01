package com.kelompok4.eduquiz.ui

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.kelompok4.eduquiz.data.local.EduQuizDatabase
import com.kelompok4.eduquiz.data.local.SoalEntity
import com.kelompok4.eduquiz.databinding.ActivityBuatSoalBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class BuatSoalActivity : AppCompatActivity() {

    private lateinit var binding: ActivityBuatSoalBinding
    private val db by lazy { EduQuizDatabase.getInstance(applicationContext) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBuatSoalBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSimpanSoal.setOnClickListener {
            simpanSoal()
        }

        setupPratinjau()
        muatDaftarSoal()
    }

    private fun setupPratinjau() {
        val updater = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) = Unit
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                updatePratinjau()
            }
            override fun afterTextChanged(s: Editable?) = Unit
        }

        binding.etPertanyaan.addTextChangedListener(updater)
        binding.etOpsiA.addTextChangedListener(updater)
        binding.etOpsiB.addTextChangedListener(updater)
        binding.etOpsiC.addTextChangedListener(updater)
        binding.etOpsiD.addTextChangedListener(updater)
        binding.etBobot.addTextChangedListener(updater)

        binding.rgKunciJawaban.setOnCheckedChangeListener { _, _ ->
            updatePratinjau()
        }

        updatePratinjau()
    }

    private fun updatePratinjau() {
        val tanya = binding.etPertanyaan.text.toString().trim()
            .ifEmpty { "Pratinjau pertanyaan akan tampil di sini." }
        val a = binding.etOpsiA.text.toString().trim().ifEmpty { "-" }
        val b = binding.etOpsiB.text.toString().trim().ifEmpty { "-" }
        val c = binding.etOpsiC.text.toString().trim().ifEmpty { "-" }
        val d = binding.etOpsiD.text.toString().trim().ifEmpty { "-" }
        val bobot = binding.etBobot.text.toString().trim().toIntOrNull()?.coerceAtLeast(1) ?: 1

        val (huruf, teksKunci) = when (binding.rgKunciJawaban.checkedRadioButtonId) {
            binding.rbA.id -> "A" to a
            binding.rbB.id -> "B" to b
            binding.rbC.id -> "C" to c
            binding.rbD.id -> "D" to d
            else -> "A" to a
        }

        binding.tvPreviewPertanyaan.text = tanya
        binding.tvPreviewBobot.text = "$bobot poin"
        binding.tvPreviewA.text = "A. $a"
        binding.tvPreviewB.text = "B. $b"
        binding.tvPreviewC.text = "C. $c"
        binding.tvPreviewD.text = "D. $d"
        binding.tvPreviewKunci.text = "✓ Kunci: $huruf. $teksKunci"
    }

    private fun simpanSoal() {
        val pertanyaan = binding.etPertanyaan.text.toString().trim()
        val opsiA = binding.etOpsiA.text.toString().trim()
        val opsiB = binding.etOpsiB.text.toString().trim()
        val opsiC = binding.etOpsiC.text.toString().trim()
        val opsiD = binding.etOpsiD.text.toString().trim()
        val bobot = binding.etBobot.text.toString().trim().toIntOrNull()?.coerceAtLeast(1) ?: 1

        val kunci = when (binding.rgKunciJawaban.checkedRadioButtonId) {
            binding.rbA.id -> "A"
            binding.rbB.id -> "B"
            binding.rbC.id -> "C"
            binding.rbD.id -> "D"
            else -> "A"
        }

        if (pertanyaan.isEmpty() || opsiA.isEmpty() || opsiB.isEmpty() || opsiC.isEmpty() || opsiD.isEmpty()) {
            Toast.makeText(this, "Lengkapi pertanyaan dan opsi A–D", Toast.LENGTH_SHORT).show()
            return
        }

        val soalBaru = SoalEntity(
            pertanyaan = pertanyaan,
            opsiA = opsiA,
            opsiB = opsiB,
            opsiC = opsiC,
            opsiD = opsiD,
            jawabanBenar = kunci,
            bobot = bobot
        )

        lifecycleScope.launch {
            withContext(Dispatchers.IO) {
                db.soalDao().insertSoal(soalBaru)
            }
            bersihkanForm()
            Toast.makeText(this@BuatSoalActivity, "Soal tersimpan", Toast.LENGTH_SHORT).show()
            muatDaftarSoal()
        }
    }

    private fun muatDaftarSoal() {
        lifecycleScope.launch {
            val daftar = withContext(Dispatchers.IO) {
                db.soalDao().getAllSoal()
            }
            binding.tvJumlahSoal.text = "Total soal tersimpan: ${daftar.size}"
            binding.tvDaftarSoal.text = if (daftar.isEmpty()) {
                "Belum ada soal."
            } else {
                daftar.mapIndexed { idx, soal ->
                    "${idx + 1}. [${soal.jawabanBenar} | bobot ${soal.bobot}] ${soal.pertanyaan}"
                }.joinToString("\n\n")
            }
        }
    }

    private fun bersihkanForm() {
        binding.etPertanyaan.text?.clear()
        binding.etOpsiA.text?.clear()
        binding.etOpsiB.text?.clear()
        binding.etOpsiC.text?.clear()
        binding.etOpsiD.text?.clear()
        binding.etBobot.setText("1")
        binding.rbA.isChecked = true
        updatePratinjau()
    }
}