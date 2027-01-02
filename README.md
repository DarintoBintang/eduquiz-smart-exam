# EduQuiz Smart Exam (`eduquiz-smart-exam`)

Aplikasi Android kuis dan ujian pintar berbasis **Kotlin**, **XML layout**, dan **Room v2**, dirancang untuk mendukung input identitas peserta, sesi ujian ber-timer, pengelolaan bank soal, serta rekap analitik.

## Identitas Kelompok
- **Kelompok:** Kelompok 4
- **Anggota:** Darinto, Neswa, Zahra
- **Aplikasi:** EduQuiz Smart Exam (Kotlin, XML, Android Room v2)

## Pembagian Tugas Singkat
| Anggota | Fokus Kontribusi |
| :--- | :--- |
| Darinto | Integrasi proyek, alur Room/Kotlin, dokumentasi & repositori |
| Neswa | Desain UI/UX Figma, aset frame & konsistensi tampilan |
| Zahra | Penyusunan alur logika/flowchart, pengujian fitur & validasi demo |
## Teknologi & Komponen Utama

- **Bahasa & UI:** Kotlin dengan tata letak **XML** (`ConstraintLayout` / `LinearLayout` / `RecyclerView` di `res/layout/`).
- **Basis Data Lokal:** Room v2 (`SoalEntity`, `HasilUjianEntity`, DAO, dan kelas Database SQLite).
- **Build System:** Gradle (Android Studio).
- **Dokumentasi Desain:** Flowchart (`.drawio` + PNG) dan 4 frame UI/UX Figma.

## Flowchart Logika

![Flowchart Logika EduQuiz](https://raw.githubusercontent.com/DarintoBintang/eduquiz-smart-exam/main/docs/diagrams/flowchart-ujian.png)

Sumber editable: [Buka di draw.io](https://app.diagrams.net/#Uhttps%3A%2F%2Fraw.githubusercontent.com%2FDarintoBintang%2Feduquiz-smart-exam%2Fmain%2Fdocs%2Fdiagrams%2Feduquiz-flow.drawio) | [File .drawio](docs/diagrams/eduquiz-flow.drawio)

## Desain UI/UX (Figma)

[Buka File Figma EduQuiz Smart Exam](https://www.figma.com/design/7oaO8xyjCmef1uTLk4y465/EduQuiz-Smart-Exam---UI-UX.?node-id=2145-7&t=8rAMhSzXzfj3aEV5-1)
| 01_Mulai_Ujian | 02_Active_Exam_Timer | 03_Buat_Soal | 04_Papan_Peringkat_Analitik |
| :---: | :---: | :---: | :---: |
|[<img src="docs/diagrams/01_Mulai_Ujian.png" alt="01_Mulai_Ujian" width="160" />](https://www.figma.com/design/7oaO8xyjCmef1uTLk4y465/EduQuiz-Smart-Exam---UI-UX.?node-id=2145-7&t=8rAMhSzXzfj3aEV5-1) | [<img src="docs/diagrams/02_Active_Exam_Timer.png" alt="02_Active_Exam_Timer" width="160" />](https://www.figma.com/design/7oaO8xyjCmef1uTLk4y465/EduQuiz-Smart-Exam---UI-UX.?node-id=2145-7&t=8rAMhSzXzfj3aEV5-1) | [<img src="docs/diagrams/03_Buat_Soal.png" alt="03_Buat_Soal" width="160" />](https://www.figma.com/design/7oaO8xyjCmef1uTLk4y465/EduQuiz-Smart-Exam---UI-UX.?node-id=2145-7&t=8rAMhSzXzfj3aEV5-1)|[<img src="docs/diagrams/04_Papan_Peringkat_Analitik.png" alt="04_Papan_Peringkat_Analitik" width="160" />](https://www.figma.com/design/7oaO8xyjCmef1uTLk4y465/EduQuiz-Smart-Exam---UI-UX.?node-id=2145-7&t=8rAMhSzXzfj3aEV5-1) |
## Rincian Fitur & Implementasi (Kotlin + XML)

- **01_Mulai_Ujian:** Validasi nama dan NIM di layar XML, navigasi ke sesi ujian atau menu pembuatan soal.
- **02_Active_Exam_Timer:** Tampilan soal pilihan ganda di XML, timer hitung mundur di Kotlin, navigasi antar-soal, dan submit otomatis/manual.
- **03_Buat_Soal:** Form input pertanyaan, opsi jawaban, dan kunci jawaban yang disimpan ke `SoalEntity` via Room v2.
- **04_Papan_Peringkat_Analitik:** Perhitungan skor, penyimpanan riwayat ke `HasilUjianEntity`, serta rekap peringkat dan rata-rata nilai.

## Struktur Proyek
```text
EduQuizSmartExam/
├── app/
│   └── src/main/
│       ├── java/com/kelompok4/eduquiz/   # Activity, Fragment, Adapter, Entity, DAO, Database
│       └── res/layout/                   # Layout XML tiap layar & item daftar
├── docs/
│   ├── diagrams/                         # Flowchart (.drawio & .png) + 4 PNG frame UI/UX
│   └── videos/                           # Rekaman uji aplikasi (video_uji_aplikasi.mp4)
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
```

## Tabel Perbandingan Pendekatan Penyimpanan & UI

| Aspek | Room v2 (Dipakai) | SharedPreferences | REST API / Cloud |
| :--- | :--- | :--- | :--- |
| Bentuk Data | Tabel terstruktur (SQLite) | Pasangan kunci-nilai sederhana | JSON via jaringan |
| Kecocokan di EduQuiz | Sangat cocok untuk bank soal & riwayat nilai | Kurang ideal untuk banyak record soal | Memerlukan server & koneksi aktif |
| Mode Offline | Native / langsung | Native / langsung | Butuh cache tambahan |
| Kueri & Urutan | Mendukung SQL (`ORDER BY`, filter) | Terbatas | Bergantung endpoint |

## Cara Menjalankan & Demo

1. Clone repositori: `git clone https://github.com/DarintoBintang/eduquiz-smart-exam.git`
2. Buka di **Android Studio**, tunggu sinkronisasi Gradle selesai.
3. Pastikan data uji awal tersedia, lalu jalankan ke emulator atau perangkat Android (atau pasang APK demo yang disiapkan).
4. Matikan fitur terjemahan otomatis browser saat membuka `README.md` di proyektor agar istilah teknis tidak berubah.

- **Video uji aplikasi:** [Unduh / lihat rekaman](docs/videos/video_uji_aplikasi.mp4)

## Unduh & Instalasi APK (Pengujian Dosen)

- **File APK:** Unduh berkas `.apk` terbaru di halaman [GitHub Releases](https://github.com/DarintoBintang/eduquiz-smart-exam/releases).
- **Persyaratan Perangkat:** Android (sesuaikan dengan `minSdk` di `app/build.gradle.kts`), mode *offline* didukung penuh.
- **Langkah Instalasi:**
  1. Buka tautan *Releases* di browser HP Android, lalu unduh file `.apk`.
  2. Jika muncul peringatan keamanan, aktifkan izin **Install unknown apps** untuk browser/pengelola berkas yang digunakan, lalu lanjutkan instalasi.
  3. Buka **EduQuiz Smart Exam** dan ikuti alur uji di bawah.

### Alur Uji Singkat untuk Pemeriksaan
1. **Mulai Ujian:** Masukkan nama dan NIM, pastikan validasi berjalan.
2. **Buat Soal (`SoalEntity`):** Tambahkan minimal 1 soal uji beserta kunci jawaban.
3. **Sesi Ujian & Timer:** Kerjakan soal, uji navigasi antar-soal, lalu *submit*.
4. **Papan Peringkat & Analitik (`HasilUjianEntity`):** Pastikan skor tercatat; *force close* lalu buka ulang aplikasi untuk memverifikasi persistensi SQLite/Room v2.
