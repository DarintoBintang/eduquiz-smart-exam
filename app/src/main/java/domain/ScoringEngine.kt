package com.kelompok4.eduquiz.domain

import com.kelompok4.eduquiz.data.local.SoalEntity

data class RingkasanNilai(
    val jumlahBenar: Int,
    val totalSoal: Int,
    val bobotBenar: Int,
    val totalBobot: Int,
    val nilai: Double
)

object ScoringEngine {
    fun hitung(
        daftarSoal: List<SoalEntity>,
        jawabanPeserta: Map<Long, String>
    ): RingkasanNilai {
        if (daftarSoal.isEmpty()) {
            return RingkasanNilai(
                jumlahBenar = 0,
                totalSoal = 0,
                bobotBenar = 0,
                totalBobot = 0,
                nilai = 0.0
            )
        }

        var jumlahBenar = 0
        var bobotBenar = 0
        var totalBobot = 0

        for (soal in daftarSoal) {
            val bobotAman = soal.bobot.coerceAtLeast(1)
            totalBobot += bobotAman

            val jawabanUser = jawabanPeserta[soal.id]?.trim()?.uppercase()
            val kunci = soal.jawabanBenar.trim().uppercase()

            if (jawabanUser == kunci) {
                jumlahBenar++
                bobotBenar += bobotAman
            }
        }

        val nilai = (bobotBenar.toDouble() / totalBobot.toDouble()) * 100.0
        return RingkasanNilai(
            jumlahBenar = jumlahBenar,
            totalSoal = daftarSoal.size,
            bobotBenar = bobotBenar,
            totalBobot = totalBobot,
            nilai = nilai
        )
    }
}