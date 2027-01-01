<<<<<<< HEAD
# EduQuiz Smart Exam (`eduquiz-smart-exam`)

Aplikasi Android kuis dan ujian pintar berbasis **Kotlin**, **XML Layout**, dan **Room v2** — Tugas Kelompok 4 (Darinto, Neswa, Zahra). Dirancang untuk mendukung input identitas peserta, sesi ujian ber-timer, pengelolaan bank soal, serta analitik/leaderboard secara lokal.

## Teknologi & Komponen Utama

- **Bahasa & UI:** Kotlin dengan tata letak **XML** (`ConstraintLayout` / `LinearLayout` / `RecyclerView` di `res/layout/`).
- **Basis Data Lokal:** Room v2 (`SoalEntity`, `HasilUjianEntity`, DAO, dan kelas Database SQLite).
- **Build System:** Gradle (Android Studio).
- **Dokumentasi Desain:** Flowchart (`.drawio` + PNG) dan 4 frame UI/UX Figma.

## Flowchart Logika

![Flowchart Logika EduQuiz](https://raw.githubusercontent.com/DarintoBintang/eduquiz-smart-exam/main/docs/diagrams/flowchart-ujian.png)

Sumber editable: [Buka di draw.io](https://app.diagrams.net/#Uhttps%3A%2F%2Fraw.githubusercontent.com%2FDarintoBintang%2Feduquiz-smart-exam%2Fmain%2Fdocs%2Fdiagrams%2Feduquiz-flow.drawio) | [File .drawio](docs/diagrams/eduquiz-flow.drawio)
=======
# eduquiz-smart-exam

Aplikasi Android **EduQuiz Smart Exam** (Kotlin, Room v2) — Tugas Kelompok 4 (Darinto, Neswa, Zahra), lengkap dengan dokumentasi alur, desain UI/UX, dan demo APK.

## Flowchart Logika

![Flowchart Logika EduQuiz](https://raw.githubusercontent.com/DarintoBintang/eduquiz-smart-exam/main/diagrams/flowchart-ujian.png)

Sumber dapat diedit: [Buka di draw.io](https://app.diagrams.net/#Uhttps%3A%2F%2Fraw.githubusercontent.com%2FDarintoBintang%2Feduquiz-smart-exam%2Fmain%2Fdiagrams%2Feduquiz-flow.drawio) | [File .drawio](diagrams/eduquiz-flow.drawio)
>>>>>>> 479a5ed44dac2c64daef30dd4e677a057e5a916a

## Desain UI/UX (Figma)

[Buka File Figma EduQuiz Smart Exam](https://www.figma.com/design/7oaO8xyjCmef1uTLk4y465/EduQuiz-Smart-Exam---UI-UX.?node-id=2145-7&t=8rAMhSzXzfj3aEV5-1)

| 01_Mulai_Ujian | 02_Active_Exam_Timer | 03_Buat_Soal | 04_Papan_Peringkat_Analitik |
<<<<<<< HEAD
| :--- | :---: | :---: | :---: |
| [<img src="https://raw.githubusercontent.com/DarintoBintang/eduquiz-smart-exam/main/docs/diagrams/01_Start_Exam.png" alt="01_Mulai_Ujian" width="160" />](https://www.figma.com/design/7oaO8xyjCmef1uTLk4y465/EduQuiz-Smart-Exam---UI-UX.?node-id=2145-7&t=8rAMhSzXzfj3aEV5-1) | [<img src="https://raw.githubusercontent.com/DarintoBintang/eduquiz-smart-exam/main/docs/diagrams/02_Active_Exam_Timer.png" alt="02_Active_Exam_Timer" width="160" />](https://www.figma.com/design/7oaO8xyjCmef1uTLk4y465/EduQuiz-Smart-Exam---UI-UX.?node-id=2145-7&t=8rAMhSzXzfj3aEV5-1) | [<img src="https://raw.githubusercontent.com/DarintoBintang/eduquiz-smart-exam/main/docs/diagrams/03_Buat_Soal.png" alt="03_Buat_Soal" width="160" />](https://www.figma.com/design/7oaO8xyjCmef1uTLk4y465/EduQuiz-Smart-Exam---UI-UX.?node-id=2145-7&t=8rAMhSzXzfj3aEV5-1) | [<img src="https://raw.githubusercontent.com/DarintoBintang/eduquiz-smart-exam/main/docs/diagrams/04_Analytics_Leaderboard.png" alt="04_Papan_Peringkat_Analitik" width="160" />](https://www.figma.com/design/7oaO8xyjCmef1uTLk4y465/EduQuiz-Smart-Exam---UI-UX.?node-id=2145-7&t=8rAMhSzXzfj3aEV5-1) |
| [Buka di Figma](https://www.figma.com/design/7oaO8xyjCmef1uTLk4y465/EduQuiz-Smart-Exam---UI-UX.?node-id=2145-7&t=8rAMhSzXzfj3aEV5-1) | [Buka di Figma](https://www.figma.com/design/7oaO8xyjCmef1uTLk4y465/EduQuiz-Smart-Exam---UI-UX.?node-id=2145-7&t=8rAMhSzXzfj3aEV5-1) | [Buka di Figma](https://www.figma.com/design/7oaO8xyjCmef1uTLk4y465/EduQuiz-Smart-Exam---UI-UX.?node-id=2145-7&t=8rAMhSzXzfj3aEV5-1) | [Buka di Figma](https://www.figma.com/design/7oaO8xyjCmef1uTLk4y465/EduQuiz-Smart-Exam---UI-UX.?node-id=2145-7&t=8rAMhSzXzfj3aEV5-1) |

## Rincian Fitur & Implementasi (Kotlin + XML)

- **01_Mulai_Ujian:** Validasi nama dan NIM di layar XML, navigasi ke sesi ujian atau menu pembuatan soal.
- **02_Active_Exam_Timer:** Tampilan soal pilihan ganda di XML, timer hitung mundur di Kotlin, navigasi antar-soal, dan submit otomatis/manual.
- **03_Buat_Soal:** Form input pertanyaan, opsi jawaban, dan kunci jawaban yang disimpan ke `SoalEntity` via Room v2.
- **04_Papan_Peringkat_Analitik:** Perhitungan skor, penyimpanan riwayat ke `HasilUjianEntity`, serta rekap peringkat dan rata-rata nilai.

## Struktur Proyek & Konfigurasi Gradle

- `app/src/main/java/com/kelompok4/eduquiz/` — Activity/Fragment, Adapter, Entity Room (`SoalEntity`, `HasilUjianEntity`), DAO, dan Database.
- `app/src/main/res/layout/` — Berkas XML antarmuka tiap layar dan item daftar.
- `build.gradle.kts` / `app/build.gradle.kts` — Dependensi AndroidX, Material XML, dan Room.
- `docs/diagrams/` — Aset flowchart (`.drawio` & `.png`) dan 4 PNG frame UI/UX.
- `dokumentasi-apk/` — Catatan rilis APK demo dan bukti pengujian instalasi (lokal / tahap finalisasi bila belum di-push).

## Tabel Perbandingan Pendekatan Penyimpanan & UI

| Aspek | Room v2 (Dipakai) | SharedPreferences | REST API / Cloud |
| :--- | :--- | :--- | :--- |
| **Bentuk Data** | Tabel terstruktur (SQLite) | Pasangan kunci-nilai sederhana | JSON via jaringan |
| **Kecocokan di EduQuiz** | Sangat cocok untuk bank soal & riwayat nilai | Kurang ideal untuk banyak record soal | Memerlukan server & koneksi aktif |
| **Mode Offline** | Native / langsung | Native / langsung | Butuh cache tambahan |
| **Kueri & Urutan** | Mendukung SQL (`ORDER BY`, filter) | Terbatas | Bergantung endpoint |
## Cara Menjalankan & Demo ke Dosen

1. Clone repositori: `git clone https://github.com/DarintoBintang/eduquiz-smart-exam.git`
2. Buka di **Android Studio**, tunggu sinkronisasi Gradle selesai.
3. Jalankan ke emulator atau perangkat Android (atau pasang APK demo yang disiapkan).
4. Matikan fitur terjemahan otomatis browser saat membuka `README.md` di proyektor agar istilah teknis tidak berubah.
=======
| :---: | :---: | :---: | :---: |
| [<img src="https://raw.githubusercontent.com/DarintoBintang/eduquiz-smart-exam/main/diagrams/01_Start_Exam.png" alt="01_Mulai_Ujian" width="160" />](https://www.figma.com/design/7oaO8xyjCmef1uTLk4y465/EduQuiz-Smart-Exam---UI-UX.?node-id=2145-7&t=8rAMhSzXzfj3aEV5-1) | [<img src="https://raw.githubusercontent.com/DarintoBintang/eduquiz-smart-exam/main/diagrams/02_Active_Exam_Timer.png" alt="02_Active_Exam_Timer" width="160" />](https://www.figma.com/design/7oaO8xyjCmef1uTLk4y465/EduQuiz-Smart-Exam---UI-UX.?node-id=2145-7&t=8rAMhSzXzfj3aEV5-1) | [<img src="https://raw.githubusercontent.com/DarintoBintang/eduquiz-smart-exam/main/diagrams/03_Buat_Soal.png" alt="03_Buat_Soal" width="160" />](https://www.figma.com/design/7oaO8xyjCmef1uTLk4y465/EduQuiz-Smart-Exam---UI-UX.?node-id=2145-7&t=8rAMhSzXzfj3aEV5-1) | [<img src="https://raw.githubusercontent.com/DarintoBintang/eduquiz-smart-exam/main/diagrams/04_Analytics_Leaderboard.png" alt="04_Papan_Peringkat_Analitik" width="160" />](https://www.figma.com/design/7oaO8xyjCmef1uTLk4y465/EduQuiz-Smart-Exam---UI-UX.?node-id=2145-7&t=8rAMhSzXzfj3aEV5-1) |
| [Buka di Figma](https://www.figma.com/design/7oaO8xyjCmef1uTLk4y465/EduQuiz-Smart-Exam---UI-UX.?node-id=2145-7&t=8rAMhSzXzfj3aEV5-1) | [Buka di Figma](https://www.figma.com/design/7oaO8xyjCmef1uTLk4y465/EduQuiz-Smart-Exam---UI-UX.?node-id=2145-7&t=8rAMhSzXzfj3aEV5-1) | [Buka di Figma](https://www.figma.com/design/7oaO8xyjCmef1uTLk4y465/EduQuiz-Smart-Exam---UI-UX.?node-id=2145-7&t=8rAMhSzXzfj3aEV5-1) | [Buka di Figma](https://www.figma.com/design/7oaO8xyjCmef1uTLk4y465/EduQuiz-Smart-Exam---UI-UX.?node-id=2145-7&t=8rAMhSzXzfj3aEV5-1) |

## Struktur Kode & Fitur Utama (`com.kelompok4.eduquiz`)

- **Lapisan Basis Data (Room v2):** `SoalEntity` (bank soal), `HasilUjianEntity` (riwayat skor & peserta), DAO, dan kelas Database lokal.
- **Alur Aplikasi:**
  1. **Mulai Ujian:** Input nama & NIM peserta, lalu pilih aksi (ujian atau kelola soal).
  2. **Sesi Ujian & Timer:** Navigasi soal, hitung mundur waktu, dan pengumpulan otomatis/manual.
  3. **Bank Soal:** Tambah/kelola pertanyaan, opsi jawaban, dan kunci.
  4. **Analitik & Leaderboard:** Hitung skor, simpan hasil ke Room, dan tampilkan peringkat.

## Cara Menjalankan Demo

1. Buka proyek di **Android Studio**, tunggu sinkronisasi Gradle selesai.
2. Jalankan ke emulator atau perangkat Android (atau pasang APK demo yang sudah disiapkan).
3. Pastikan data uji awal tersedia agar alur demo langsung terlihat.
>>>>>>> 479a5ed44dac2c64daef30dd4e677a057e5a916a
