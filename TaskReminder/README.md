# Task Reminder

Aplikasi Android UAS Pemrograman Bergerak (IF701) — Universitas Siber Asia.

**Nama:** Johan Cahyadi
**NIM:** 230401010155

## Fitur
- Splash Screen (±3 detik) → Dashboard
- Dashboard dengan Bottom Navigation: Data Aktivitas, Pengaturan, Tentang
- Data Aktivitas: tampil, tambah, ubah, hapus — disimpan di **Room Database**
- Pengaturan: Nama Pengguna & Status Notifikasi — disimpan di **SharedPreferences**
- Background Task (±5 detik, via **WorkManager**) dengan ProgressBar
- Notification "Sinkronisasi Berhasil" setelah Background Task selesai

## Cara Menjalankan
1. Buka folder ini di Android Studio (File > Open).
2. Tunggu proses Gradle Sync selesai.
3. Jalankan (Run ▶) pada emulator atau perangkat Android (minSdk 24 / Android 7.0+).

## Struktur Kode
```
app/src/main/java/com/johancahyadi/taskreminder/
├── SplashActivity.kt
├── DashboardActivity.kt
├── data/                 (Room: Entity, DAO, Database)
├── ui/aktivitas/         (Fragment + Adapter + Tambah/Edit Activity)
├── ui/pengaturan/        (Fragment Pengaturan + Background Task)
├── ui/tentang/           (Fragment Tentang)
├── viewmodel/            (ViewModel untuk Data Aktivitas)
├── util/                 (SharedPreferences & Notification Helper)
└── worker/               (WorkManager untuk Background Task)
```
