package com.kelompok4.eduquiz.ui

import android.os.Bundle
import android.os.CountDownTimer
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.kelompok4.eduquiz.MainActivity
import com.kelompok4.eduquiz.data.local.EduQuizDatabase
import com.kelompok4.eduquiz.data.local.HasilUjianEntity
import com.kelompok4.eduquiz.data.local.SoalEntity
import com.kelompok4.eduquiz.databinding.ActivityExamBinding
import com.kelompok4.eduquiz.domain.ScoringEngine
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.util.Locale

class ExamActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_NAMA_PESERTA = "extra_nama_peserta"
    }

    private lateinit var binding: ActivityExamBinding
    private lateinit var namaPeserta: String
    private var nimPeserta: String = ""
    private val db by lazy { EduQuizDatabase.getInstance(applicationContext) }
    private val localeId = Locale("id", "ID")

    private var daftarSoal: List<SoalEntity> = emptyList()
    private var indeksAktif = 0
    private val jawabanPeserta = mutableMapOf<Long, String>()

    private var hitungMundur: CountDownTimer? = null
    private var sisaWaktuMillis = 10 * 60 * 1000L
    private var sudahDikumpulkan = false
    private var timerSudahJalan = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityExamBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val namaDariIntent = intent.getStringExtra(EXTRA_NAMA_PESERTA)?.trim().orEmpty()
        if (namaDariIntent.isEmpty()) {
            Toast.makeText(
                this,
                "Nama peserta tidak valid. Silakan isi di layar awal.",
                Toast.LENGTH_SHORT
            ).show()
            finish()
            return
        }
        namaPeserta = namaDariIntent
        nimPeserta = intent.getStringExtra(MainActivity.EXTRA_NIM_PESERTA)?.trim().orEmpty()

        val durasiMenit = intent.getIntExtra("DURASI_MENIT", 10).coerceAtLeast(1)
        sisaWaktuMillis = durasiMenit * 60 * 1000L

        binding.tvPesertaAktif.text = if (nimPeserta.isNotEmpty()) {
            "Peserta: $namaPeserta ($nimPeserta)"
        } else {
            "Peserta: $namaPeserta"
        }

        binding.rgPilihan.setOnCheckedChangeListener { _, checkedId ->
            if (!sudahDikumpulkan) {
                simpanPilihanAktif(checkedId)
            }
        }

        binding.btnSebelumnya.setOnClickListener {
            if (!sudahDikumpulkan && indeksAktif > 0) {
                indeksAktif--
                tampilkanSoal()
            }
        }

        binding.btnBerikutnya.setOnClickListener {
            if (!sudahDikumpulkan && indeksAktif < daftarSoal.lastIndex) {
                indeksAktif++
                tampilkanSoal()
            }
        }

        binding.btnKumpulkan.setOnClickListener {
            konfirmasiKumpulkanUjian()
        }

        muatSoal()
    }

    private fun simpanPilihanAktif(checkedId: Int) {
        val soal = daftarSoal.getOrNull(indeksAktif) ?: return
        val pilihan = when (checkedId) {
            binding.rbOpsiA.id -> "A"
            binding.rbOpsiB.id -> "B"
            binding.rbOpsiC.id -> "C"
            binding.rbOpsiD.id -> "D"
            else -> null
        }
        if (pilihan != null) {
            jawabanPeserta[soal.id] = pilihan
        }
    }

    private fun muatSoal() {
        lifecycleScope.launch {
            val hasilSoal = withContext(Dispatchers.IO) {
                db.soalDao().getAllSoal()
            }
            if (isFinishing || isDestroyed) return@launch

            daftarSoal = hasilSoal
            if (daftarSoal.isEmpty()) {
                binding.tvProgressSoal.text = "Soal 0 / 0"
                binding.progressSoal.progress = 0
                binding.tvPertanyaan.text = "Belum ada soal. Tambahkan dulu di menu Buat Soal."
                setKontrolUjianAktif(false)
                return@launch
            }

            indeksAktif = 0
            sudahDikumpulkan = false
            setKontrolUjianAktif(true)
            tampilkanSoal()
            if (!timerSudahJalan) {
                mulaiTimer()
            }
        }
    }

    private fun mulaiTimer() {
        timerSudahJalan = true
        hitungMundur?.cancel()
        hitungMundur = object : CountDownTimer(sisaWaktuMillis, 1000L) {
            override fun onTick(millisUntilFinished: Long) {
                sisaWaktuMillis = millisUntilFinished
                val totalDetik = millisUntilFinished / 1000L
                val menit = totalDetik / 60L
                val detik = totalDetik % 60L
                binding.tvTimer.text = String.format(localeId, "%02d:%02d", menit, detik)
            }

            override fun onFinish() {
                sisaWaktuMillis = 0L
                binding.tvTimer.text = "00:00"
                if (!sudahDikumpulkan && !isFinishing && !isDestroyed) {
                    Toast.makeText(
                        this@ExamActivity,
                        "Waktu habis, ujian dikumpulkan otomatis.",
                        Toast.LENGTH_SHORT
                    ).show()
                    kumpulkanUjian()
                }
            }
        }.start()
    }

    private fun tampilkanSoal() {
        val soal = daftarSoal.getOrNull(indeksAktif) ?: return
        binding.tvProgressSoal.text = "Soal ${indeksAktif + 1} / ${daftarSoal.size} (Bobot ${soal.bobot})"
        binding.progressSoal.progress = ((indeksAktif + 1) * 100) / daftarSoal.size
        binding.tvPertanyaan.text = soal.pertanyaan
        binding.rbOpsiA.text = "A. ${soal.opsiA}"
        binding.rbOpsiB.text = "B. ${soal.opsiB}"
        binding.rbOpsiC.text = "C. ${soal.opsiC}"
        binding.rbOpsiD.text = "D. ${soal.opsiD}"

        binding.rgPilihan.setOnCheckedChangeListener(null)
        when (jawabanPeserta[soal.id]) {
            "A" -> binding.rgPilihan.check(binding.rbOpsiA.id)
            "B" -> binding.rgPilihan.check(binding.rbOpsiB.id)
            "C" -> binding.rgPilihan.check(binding.rbOpsiC.id)
            "D" -> binding.rgPilihan.check(binding.rbOpsiD.id)
            else -> binding.rgPilihan.clearCheck()
        }
        binding.rgPilihan.setOnCheckedChangeListener { _, checkedId ->
            if (!sudahDikumpulkan) {
                simpanPilihanAktif(checkedId)
            }
        }

        val aktif = !sudahDikumpulkan
        binding.btnSebelumnya.isEnabled = aktif && indeksAktif > 0
        binding.btnBerikutnya.isEnabled = aktif && indeksAktif < daftarSoal.lastIndex
    }

    private fun konfirmasiKumpulkanUjian() {
        if (daftarSoal.isEmpty() || sudahDikumpulkan) return

        val terjawab = jawabanPeserta.count { (soalId, pilihan) ->
            pilihan.isNotBlank() && daftarSoal.any { it.id == soalId }
        }
        val belumTerjawab = (daftarSoal.size - terjawab).coerceAtLeast(0)
        val pesan = if (belumTerjawab > 0) {
            "Masih ada $belumTerjawab soal belum dijawab. Yakin ingin mengumpulkan ujian?"
        } else {
            "Semua soal sudah dijawab. Yakin ingin mengumpulkan ujian?"
        }

        AlertDialog.Builder(this)
            .setTitle("Kumpulkan Ujian")
            .setMessage(pesan)
            .setPositiveButton("Kumpulkan") { _, _ -> kumpulkanUjian() }
            .setNegativeButton("Batal", null)
            .show()
    }

    private fun kumpulkanUjian() {
        if (daftarSoal.isEmpty() || sudahDikumpulkan) return
        sudahDikumpulkan = true
        hitungMundur?.cancel()
        setKontrolUjianAktif(false)

        val ringkasan = ScoringEngine.hitung(daftarSoal, jawabanPeserta)

        val hasil = HasilUjianEntity(
            namaPeserta = namaPeserta,
            nimPeserta = nimPeserta,
            jumlahBenar = ringkasan.jumlahBenar,
            totalSoal = ringkasan.totalSoal,
            nilai = ringkasan.nilai,
            tanggalMillis = System.currentTimeMillis()
        )

        lifecycleScope.launch {
            withContext(Dispatchers.IO) {
                db.hasilUjianDao().insertHasil(hasil)
            }
            if (isFinishing || isDestroyed) return@launch

            val nilaiFormatted = String.format(localeId, "%.1f", ringkasan.nilai)
            binding.tvRingkasanNilai.visibility = View.VISIBLE
            binding.tvRingkasanNilai.text =
                "Nilai $namaPeserta: $nilaiFormatted (${ringkasan.jumlahBenar}/${ringkasan.totalSoal} benar, bobot ${ringkasan.bobotBenar}/${ringkasan.totalBobot})"
            binding.scrollExam.post {
                binding.scrollExam.smoothScrollTo(0, binding.tvRingkasanNilai.bottom)
            }
            Toast.makeText(this@ExamActivity, "Hasil ujian tersimpan", Toast.LENGTH_SHORT).show()
        }
    }

    private fun setKontrolUjianAktif(aktif: Boolean) {
        binding.btnKumpulkan.isEnabled = aktif
        binding.btnSebelumnya.isEnabled = aktif && indeksAktif > 0
        binding.btnBerikutnya.isEnabled = aktif && indeksAktif < daftarSoal.lastIndex
        for (i in 0 until binding.rgPilihan.childCount) {
            binding.rgPilihan.getChildAt(i).isEnabled = aktif
        }
    }

    override fun onDestroy() {
        hitungMundur?.cancel()
        super.onDestroy()
    }
}