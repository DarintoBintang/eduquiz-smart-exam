package com.kelompok4.eduquiz.ui

import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.kelompok4.eduquiz.R
import com.kelompok4.eduquiz.data.local.EduQuizDatabase
import com.kelompok4.eduquiz.data.local.HasilUjianEntity
import com.kelompok4.eduquiz.databinding.ActivityAnalyticsBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class AnalyticsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAnalyticsBinding
    private val db by lazy { EduQuizDatabase.getInstance(applicationContext) }
    private val localeId = Locale.forLanguageTag("id-ID")
    private val dateFormatter = SimpleDateFormat("dd MMM yyyy • HH:mm", localeId)

    private var sedangReset = false
    private var dialogReset: AlertDialog? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAnalyticsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Tekan lama pada ringkasan analisis atau badge Data contoh untuk reset data uji
        binding.tvRingkasanAnalisis.setOnLongClickListener {
            konfirmasiResetDataUji()
            true
        }
        binding.btnBadgeLeaderboard.setOnLongClickListener {
            konfirmasiResetDataUji()
            true
        }
    }

    override fun onResume() {
        super.onResume()
        muatHasilUjian()
    }

    private fun muatHasilUjian() {
        lifecycleScope.launch {
            val daftarHasil: List<HasilUjianEntity> = withContext(Dispatchers.IO) {
                db.hasilUjianDao().getAllHasilDesc()
            }
            if (isFinishing || isDestroyed) return@launch

            if (daftarHasil.isEmpty()) {
                binding.tvStatPeserta.text = "0"
                binding.tvStatRata.text = formatSkor(0.0)
                binding.tvStatTertinggi.text = formatSkor(0.0)
                binding.tvRingkasanAnalisis.text = "Belum ada hasil ujian tersimpan."
                binding.containerDaftarHasil.removeAllViews()
                binding.containerDaftarHasil.addView(
                    TextView(this@AnalyticsActivity).apply {
                        text = "-"
                        setTextColor(Color.parseColor("#64748B"))
                        textSize = 14f
                        setPadding(36, 36, 36, 36)
                    }
                )
                return@launch
            }

            val urutan = daftarHasil.sortedWith(
                compareByDescending<HasilUjianEntity> { it.nilai }
                    .thenBy { it.tanggalMillis }
            )

            val jumlahPeserta = urutan.size
            val rataRata = urutan.map { it.nilai }.average()
            val tertinggi = urutan.maxOf { it.nilai }
            val juara = urutan.first()

            binding.tvStatPeserta.text = jumlahPeserta.toString()
            binding.tvStatRata.text = formatAngkaRingkas(rataRata)
            binding.tvStatTertinggi.text = formatAngkaRingkas(tertinggi)
            binding.tvRingkasanAnalisis.text =
                "Terbaik: ${juara.namaPeserta} (${formatAngkaRingkas(tertinggi)})"

            binding.containerDaftarHasil.removeAllViews()
            val inflater = layoutInflater

            urutan.forEachIndexed { index, item ->
                val row = inflater.inflate(
                    R.layout.item_leaderboard_row,
                    binding.containerDaftarHasil,
                    false
                )

                val tvNomor = row.findViewById<TextView>(R.id.tvNomorRank)
                val tvNama = row.findViewById<TextView>(R.id.tvNamaPeserta)
                val tvWaktu = row.findViewById<TextView>(R.id.tvWaktuPeserta)
                val tvSkor = row.findViewById<TextView>(R.id.tvSkorBadge)

                val rankText = String.format(localeId, "%02d", index + 1)
                tvNomor.text = rankText
                if (index == 0) {
                    tvNomor.backgroundTintList = ColorStateList.valueOf(Color.parseColor("#4F46E5"))
                    tvNomor.setTextColor(Color.WHITE)
                } else {
                    tvNomor.backgroundTintList = ColorStateList.valueOf(Color.parseColor("#F1F5F9"))
                    tvNomor.setTextColor(Color.parseColor("#64748B"))
                }

                tvNama.text = item.namaPeserta

                val nimClean = ambilNimOpsional(item)
                val waktuDanSoal = "${dateFormatter.format(Date(item.tanggalMillis))} • ${item.jumlahBenar}/${item.totalSoal}"
                tvWaktu.text = if (nimClean.isNotEmpty()) {
                    "NIM $nimClean • $waktuDanSoal"
                } else {
                    waktuDanSoal
                }

                tvSkor.text = formatAngkaRingkas(item.nilai)
                if (item.nilai >= 80.0) {
                    tvSkor.backgroundTintList = ColorStateList.valueOf(Color.parseColor("#DCFCE7"))
                    tvSkor.setTextColor(Color.parseColor("#15803D"))
                } else {
                    tvSkor.backgroundTintList = ColorStateList.valueOf(Color.parseColor("#EDE9FE"))
                    tvSkor.setTextColor(Color.parseColor("#5B21B6"))
                }

                binding.containerDaftarHasil.addView(row)

                if (index < urutan.lastIndex) {
                    val divider = View(this@AnalyticsActivity).apply {
                        layoutParams = LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            1
                        )
                        setBackgroundColor(Color.parseColor("#E2E8F0"))
                    }
                    binding.containerDaftarHasil.addView(divider)
                }
            }
        }
    }

    private fun ambilNimOpsional(item: HasilUjianEntity): String {
        return try {
            val field = item.javaClass.declaredFields.firstOrNull {
                it.name.equals("nimPeserta", ignoreCase = true) ||
                        it.name.equals("nim", ignoreCase = true)
            } ?: return ""
            field.isAccessible = true
            (field.get(item) as? String)?.trim().orEmpty()
        } catch (_: Exception) {
            ""
        }
    }

    private fun konfirmasiResetDataUji() {
        if (sedangReset || dialogReset?.isShowing == true) return

        dialogReset = AlertDialog.Builder(this)
            .setTitle("Reset Data Uji")
            .setMessage("Hapus semua data hasil ujian saat ini dan ganti dengan 4 data contoh untuk demo?")
            .setPositiveButton("Reset") { _, _ -> resetDataUji() }
            .setNegativeButton("Batal", null)
            .create()
            .also { it.show() }
    }

    private fun resetDataUji() {
        if (sedangReset) return
        sedangReset = true

        lifecycleScope.launch {
            try {
                withContext(Dispatchers.IO) {
                    val dao = db.hasilUjianDao()
                    dao.deleteAllHasil()

                    val sekarang = System.currentTimeMillis()
                    val sampel = listOf(
                        buatSampelHasil(
                            nama = "Lintang Wengi",
                            nim = "230401001",
                            nilai = 100.0,
                            benar = 4,
                            total = 4,
                            tanggalMillis = sekarang - 40_000L
                        ),
                        buatSampelHasil(
                            nama = "Bima Saputra",
                            nim = "230401002",
                            nilai = 75.0,
                            benar = 3,
                            total = 4,
                            tanggalMillis = sekarang - 30_000L
                        ),
                        buatSampelHasil(
                            nama = "Citra Lestari",
                            nim = "230401003",
                            nilai = 75.0,
                            benar = 3,
                            total = 4,
                            tanggalMillis = sekarang - 20_000L
                        ),
                        buatSampelHasil(
                            nama = "Dimas Pratama",
                            nim = "230401004",
                            nilai = 50.0,
                            benar = 2,
                            total = 4,
                            tanggalMillis = sekarang - 10_000L
                        )
                    )
                    sampel.forEach { dao.insertHasil(it) }
                }

                if (isFinishing || isDestroyed) return@launch
                muatHasilUjian()
                Toast.makeText(this@AnalyticsActivity, "Data uji berhasil direset.", Toast.LENGTH_SHORT).show()
            } finally {
                sedangReset = false
            }
        }
    }

    private fun buatSampelHasil(
        nama: String,
        nim: String,
        nilai: Double,
        benar: Int,
        total: Int,
        tanggalMillis: Long
    ): HasilUjianEntity {
        val base = HasilUjianEntity(
            namaPeserta = nama,
            nilai = nilai,
            jumlahBenar = benar,
            totalSoal = total,
            tanggalMillis = tanggalMillis
        )
        return try {
            val field = base.javaClass.declaredFields.firstOrNull {
                it.name.equals("nimPeserta", ignoreCase = true) ||
                        it.name.equals("nim", ignoreCase = true)
            }
            if (field != null) {
                field.isAccessible = true
                field.set(base, nim)
            }
            base
        } catch (_: Exception) {
            base
        }
    }

    private fun formatAngkaRingkas(nilai: Double): String {
        return if (nilai % 1.0 == 0.0) {
            nilai.toInt().toString()
        } else {
            formatSkor(nilai)
        }
    }

    private fun formatSkor(nilai: Double): String {
        return String.format(localeId, "%.1f", nilai)
    }

    override fun onDestroy() {
        dialogReset?.dismiss()
        dialogReset = null
        super.onDestroy()
    }
}