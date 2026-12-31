# eduquiz-smart-exam

Aplikasi Android **EduQuiz Smart Exam** (Kotlin, Room v2) — Tugas Kelompok 4 (Darinto, Neswa, Zahra), lengkap dengan dokumentasi alur, desain UI/UX, dan demo APK.

## Flowchart Logika

![Flowchart Logika EduQuiz](https://raw.githubusercontent.com/DarintoBintang/eduquiz-smart-exam/main/diagrams/flowchart-ujian.png)

Sumber dapat diedit: [Buka di draw.io](https://app.diagrams.net/#Uhttps%3A%2F%2Fraw.githubusercontent.com%2FDarintoBintang%2Feduquiz-smart-exam%2Fmain%2Fdiagrams%2Feduquiz-flow.drawio) | [File .drawio](diagrams/eduquiz-flow.drawio)

## Desain UI/UX (Figma)

[Buka File Figma EduQuiz Smart Exam](https://www.figma.com/design/7oaO8xyjCmef1uTLk4y465/EduQuiz-Smart-Exam---UI-UX.?node-id=2145-7&t=8rAMhSzXzfj3aEV5-1)

| 01_Mulai_Ujian | 02_Active_Exam_Timer | 03_Buat_Soal | 04_Papan_Peringkat_Analitik |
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
