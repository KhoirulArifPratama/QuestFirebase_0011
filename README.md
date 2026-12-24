# QuestFirebase_0011 - Aplikasi Data Siswa Firebase (Pertemuan 14 & 15)

## 📌 Identitas Pengembang
- **Nama:** Khoirul Arif Pratama
- **NIM:** 20240140011
- **Repository:** https://github.com/KhoirulArifPratama/QuestFirebase_0011.git

---

## 📱 Tangkapan Layar Tampilan & Fitur Aplikasi (App UI Screenshots)

### 1. Halaman Utama / Home Screen (Daftar Siswa)
![HomeScreen](screenshots/app_ui/HomeScreen.png)

### 2. Halaman Tambah Siswa / Entry Screen (Form Input Data)
![EntrySiswaScreen](screenshots/app_ui/EntrySiswaScreen.png)

### 3. Halaman Detail Siswa (Detail & Aksi Hapus)
![HalamanDetailScreen](screenshots/app_ui/HalamanDetailScreen.png)

### 4. Halaman Edit Siswa (Form Update Data)
![HalamanEditScreen](screenshots/app_ui/HalamanEditScreen.png)

### 5. Bukti Pengujian Operasi Aplikasi
![Pengujian 1](screenshots/app_ui/Screenshot%202026-11-26%20210031.png)
![Pengujian 2](screenshots/app_ui/Screenshot%202026-11-26%20210040.png)
![Pengujian 3](screenshots/app_ui/Screenshot%202026-11-26%20210047.png)
![Pengujian 4](screenshots/app_ui/Screenshot%202026-11-26%20210058.png)

---

## 📁 Dokumentasi Kode Pertemuan 14 (Minggu Lalu)

### 1. Structure Project & Manifest
![Susunan Project](screenshots/pertemuan14/Susunan%20Project.png)
![AndroidManifest](screenshots/pertemuan14/AndroidManifest.png)

### 2. Model Data & Repositori
![Siswa Model](screenshots/pertemuan14/Siswa.kt.png)
![Repository Siswa](screenshots/pertemuan14/ReposiitorySiswa.kt.png)
![Container App](screenshots/pertemuan14/ContainerApp.kt.png)

### 3. ViewModel & Provider
![Home ViewModel](screenshots/pertemuan14/HomeViewModel.kt.png)
![Entry ViewModel](screenshots/pertemuan14/EntryViewModel.kt.png)
![Penyedia ViewModel](screenshots/pertemuan14/PenyediaViewModel.kt.png)

### 4. Navigasi & Destinasi Aplikasi
![Destinasi Navigasi](screenshots/pertemuan14/DestinasiNavigasi.kt.png)
![Destinasi Home](screenshots/pertemuan14/DestinasiHome.kt.png)
![Destinasi Entry](screenshots/pertemuan14/DestinasiEntry.kt.png)
![Destinasi Detail](screenshots/pertemuan14/DestinasiDetail.kt.png)
![Destinasi Edit](screenshots/pertemuan14/DestinasiEdit.kt.png)
![Peta Navigasi](screenshots/pertemuan14/PetaNavigasi.kt.png)

### 5. Antarmuka Pengguna (UI)
![Halaman Home](screenshots/pertemuan14/HalamanHome.kt.png)
![Halaman Entry](screenshots/pertemuan14/HalamanEntry.kt.png)
![Siswa TopAppBar](screenshots/pertemuan14/SiswaTopAppBar.kt.png)
![MainActivity](screenshots/pertemuan14/MainActivity.kt.png)

---

## 🚀 Dokumentasi Kode Pertemuan 15 (Tugas Lanjutan / Minggu Ini)

### 1. Modul Repositori Firebase Firestore (CRUD Data Layer)
![Repository Siswa P15](screenshots/pertemuan15/RepositorySiswa.kt.png)

### 2. Halaman Home (Auto Refresh & Display)
![Halaman Home P15](screenshots/pertemuan15/HalamanHome.kt%20(2).png)

### 3. Halaman Detail Siswa & Fitur Hapus Data
![Halaman Detail P15](screenshots/pertemuan15/HalamanDetail.kt.png)
![Detail ViewModel P15](screenshots/pertemuan15/DetailViewModel.kt.png)

### 4. Halaman Edit Siswa & Fitur Update Data
![Halaman Edit P15](screenshots/pertemuan15/HalamanEdit.kt.png)
![Edit ViewModel P15](screenshots/pertemuan15/EditViewModel.kt.png)

### 5. Arsitektur Factory & Control Navigasi
![Penyedia ViewModel P15](screenshots/pertemuan15/PenyediaViewModel.kt%20(2).png)
![Peta Navigasi P15](screenshots/pertemuan15/PetaNavigasi.kt%20(2).png)

---

## Pemisahan & Riwayat Commit
- **Pertemuan 14:** 24 Commit (Ter-date 7 hari lalu / *last week*)
- **Pertemuan 15:** 22 Commit (Ter-date hari ini / *today*)
- **Total Commit:** **46 Commit**

---

## Fitur Utama Aplikasi
- **Create (Tambah Data):** Mengisi formulir data siswa baru (Nama, Alamat, Telepon).
- **Read (Tampil Data):** Menampilkan daftar seluruh siswa dan rincian detail data siswa.
- **Update (Ubah Data):** Memperbarui informasi siswa secara langsung ke Cloud Firestore.
- **Delete (Hapus Data):** Menghapus data siswa dari database Firestore.

---

## Status Verifikasi Build
- `./gradlew :app:assembleDebug` ➜ **BUILD SUCCESSFUL**
- `./gradlew :app:unitTests` ➜ **BUILD SUCCESSFUL**
