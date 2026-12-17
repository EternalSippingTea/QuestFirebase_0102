# Data Siswa App - Firebase Firestore Integration

A modern Android application built using **Jetpack Compose**, **Material 3**, **Coroutines**, and **Firebase Firestore** following Clean Architecture principles (MVVM + Repository Pattern).

---

## 📱 Features

- **Read / Display Data**: Real-time listing of student records from Firebase Firestore.
- **Create (Add Siswa)**: Add new student entries with real-time field validation.
- **Data Persistence**: Automatic data recovery and persistence across app restarts.
- **Firebase Firestore Integration**: Cloud database storage for all student records.

---

## 📸 Screenshot Hasil Running & Operasi

### 1. Form Tambah Data Siswa (Nonaktif / Validasi Belum Lengkap)
Tombol `Submit` dalam kondisi nonaktif selama field wajib (`Nama Siswa*`, `Alamat Siswa*`, `Telpon Siswa*`) belum terisi lengkap.

![Form Tambah Data Siswa - Nonaktif](docs/screenshots/01_form_tambah_disabled.png)

---

### 2. Form Tambah Data Siswa (Aktif / Validasi Terpenuhi)
Setelah seluruh field diisi (`Farhan`, `Tokyo`, `081234567890`), validasi terpenuhi dan tombol `Submit` aktif untuk menyimpan data ke Cloud Firestore.

![Form Tambah Data Siswa - Aktif](docs/screenshots/02_form_tambah_aktif.png)

---

### 3. Halaman Utama Setelah Menambah Data
Setelah menekan `Submit`, data berhasil disimpan ke Cloud Firestore dan langsung ditampilkan pada daftar siswa di `HomeScreen`.

![Halaman Utama Setelah Menambah Data](docs/screenshots/03_halaman_utama_setelah_tambah.png)

---

### 4. Uji Persistensi Data / Aplikasi Dibuka Ulang
Setelah aplikasi ditutup paksa (force-stop) dan dijalankan ulang, data siswa tetap dimuat kembali dari server Cloud Firestore.

![Uji Persistensi Data](docs/screenshots/04_uji_persistensi_data.png)

---

### 5. Verifikasi Data di Firebase Cloud Firestore Console
Dokumen siswa tersimpan pada koleksi `siswa` di Firebase Cloud Firestore.

![Verifikasi Firebase Console](docs/screenshots/05_verifikasi_firebase_console.png)

---

