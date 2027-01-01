package com.kelompok4.eduquiz

import android.content.Intent
import android.os.Bundle
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.NumberPicker
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.kelompok4.eduquiz.data.local.EduQuizDatabase
import com.kelompok4.eduquiz.databinding.ActivityMainBinding
import com.kelompok4.eduquiz.ui.AnalyticsActivity
import com.kelompok4.eduquiz.ui.BuatSoalActivity
import com.kelompok4.eduquiz.ui.ExamActivity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val db by lazy { EduQuizDatabase.getInstance(applicationContext) }

    private val prefsName = "eduquiz_prefs"
    private val keyDurasiMenit = "durasi_menit"
    private val defaultDurasiMenit = 10

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.tvInfoUjian.setOnClickListener {
            tampilkanDialogAturDurasi()
        }

        binding.btnBuatSoal.setOnClickListener {
            startActivity(Intent(this, BuatSoalActivity::class.java))
        }

        binding.btnMulaiUjian.setOnClickListener {
            val namaPeserta = binding.etNamaPesertaMain.text.toString().trim()
            val nimPeserta = binding.etNimPesertaMain.text.toString().trim()

            if (namaPeserta.isEmpty()) {
                binding.etNamaPesertaMain.error = "Masukkan nama peserta terlebih dahulu"
                binding.etNamaPesertaMain.requestFocus()
                return@setOnClickListener
            }
            binding.etNamaPesertaMain.error = null

            if (nimPeserta.isEmpty()) {
                binding.etNimPesertaMain.error = "Masukkan NIM peserta terlebih dahulu"
                binding.etNimPesertaMain.requestFocus()
                return@setOnClickListener
            }
            binding.etNimPesertaMain.error = null

            val durasiMenit = getSharedPreferences(prefsName, MODE_PRIVATE)
                .getInt(keyDurasiMenit, defaultDurasiMenit)

            val intent = Intent(this, ExamActivity::class.java).apply {
                putExtra(ExamActivity.EXTRA_NAMA_PESERTA, namaPeserta)
                putExtra(EXTRA_NIM_PESERTA, nimPeserta)
                putExtra("DURASI_MENIT", durasiMenit)
            }
            startActivity(intent)
        }

        binding.btnAnalisis.setOnClickListener {
            startActivity(Intent(this, AnalyticsActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        perbaruiInfoUjian()
    }

    private fun perbaruiInfoUjian() {
        val durasiMenit = getSharedPreferences(prefsName, MODE_PRIVATE)
            .getInt(keyDurasiMenit, defaultDurasiMenit)
        val durasiText = formatDurasi(durasiMenit)

        lifecycleScope.launch {
            val totalSoal = withContext(Dispatchers.IO) {
                db.soalDao().getAllSoal().size
            }
            binding.tvInfoUjian.text = "Total soal: $totalSoal • Durasi: $durasiText"
        }
    }

    private fun formatDurasi(totalMenit: Int): String {
        val jam = totalMenit / 60
        val menit = totalMenit % 60
        return if (jam > 0) {
            String.format("%02d:%02d:00", jam, menit)
        } else {
            String.format("%02d:00", menit)
        }
    }

    private fun tampilkanDialogAturDurasi() {
        val prefs = getSharedPreferences(prefsName, MODE_PRIVATE)
        val totalMenitSaatIni = prefs.getInt(keyDurasiMenit, defaultDurasiMenit)
        val jamAwal = totalMenitSaatIni / 60
        val menitAwal = totalMenitSaatIni % 60

        val container = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
            setPadding(48, 32, 48, 16)
        }

        val npJam = NumberPicker(this).apply {
            minValue = 0
            maxValue = 10
            value = jamAwal
        }

        val npMenit = NumberPicker(this).apply {
            minValue = 0
            maxValue = 59
            value = menitAwal
        }

        container.addView(npJam)
        container.addView(TextView(this).apply {
            text = " jam  "
            gravity = Gravity.CENTER_VERTICAL
        })
        container.addView(npMenit)
        container.addView(TextView(this).apply {
            text = " menit"
            gravity = Gravity.CENTER_VERTICAL
        })

        AlertDialog.Builder(this)
            .setTitle("Atur Durasi Ujian")
            .setView(container)
            .setPositiveButton("Simpan") { _, _ ->
                val totalMenitBaru = (npJam.value * 60 + npMenit.value).coerceAtLeast(1)
                prefs.edit().putInt(keyDurasiMenit, totalMenitBaru).apply()
                perbaruiInfoUjian()
            }
            .setNegativeButton("Batal", null)
            .show()
    }

    companion object {
        const val EXTRA_NIM_PESERTA = "extra_nim_peserta"
    }
}