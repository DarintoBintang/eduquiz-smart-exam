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

## Desain UI/UX (Figma)

[Buka File Figma EduQuiz Smart Exam](https://www.figma.com/design/7oaO8xyjCmef1uTLk4y465/EduQuiz-Smart-Exam---UI-UX.?node-id=2145-7&t=8rAMhSzXzfj3aEV5-1)

| 01_Mulai_Ujian | 02_Active_Exam_Timer | 03_Buat_Soal | 04_Papan_Peringkat_Analitik |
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