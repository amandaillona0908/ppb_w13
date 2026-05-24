# 🎓 Student Registration App

Aplikasi **Registrasi Siswa** berbasis CRUD dengan MVVM Architecture dan Room Database.

## 👨‍🎓 Identitas

| Field | Detail |
|-------|--------|
| **Nama** | Amanda Illona Farrel |
| **NRP** | 5025221056 |
| **Mata Kuliah** | Pemrograman Perangkat Bergerak (C) |

## ✨ Fitur

- ➕ **Tambah Siswa** → Input nama & email dengan validasi
- ✏️ **Edit Siswa** → Update data siswa lewat dialog interaktif
- 🗑️ **Hapus Siswa** → Hapus data dengan konfirmasi dialog
- 📋 **List Siswa** → Tampilkan semua siswa secara real-time
- 🔍 **Search** → Cari siswa berdasarkan nama atau email
- 🔤 **Sort A-Z / Z-A** → Urutkan daftar siswa berdasarkan nama
- 🌓 **Theme Toggle** → Light / Dark / Mengikuti sistem (persistent)
- ✅ **Email Validation** → Validasi format email dengan regex
- 💾 **Room Database** → Penyimpanan data lokal secara persistent
- 🎨 **Modern UI** → Jetpack Compose dengan Material Design 3 + gradient

## 🛠️ Tech Stack

- **Kotlin** → Bahasa pemrograman
- **Jetpack Compose** → UI toolkit modern
- **Room Database** → SQLite abstraction
- **MVVM Architecture** → State management
- **Kotlin Coroutines + Flow** → Async & reactive programming
- **Material Design 3** → Design system
- **SharedPreferences** → Persistensi preferensi theme

## 🚀 Cara Run

1. Buka project di Android Studio
2. Sync Gradle (File → Sync Project with Gradle Files)
3. Klik Run ▶️

## 🧪 Cara Pakai

**Tambah Siswa:**
- Input nama (wajib diisi)
- Input email (harus format email valid, contoh: `user@example.com`)
- Tombol "Tambah Siswa" otomatis aktif kalau form valid
- Klik **Tambah Siswa**

**Edit Siswa:**
- Klik icon ✏️ pada card siswa
- Edit nama dan/atau email di dialog
- Klik **Simpan**

**Hapus Siswa:**
- Klik icon 🗑️ pada card siswa
- Konfirmasi di dialog → klik **Hapus**

**Search & Sort:**
- Ketik di search bar untuk cari berdasarkan nama atau email
- Klik tombol panah ↑/↓ untuk toggle urutan A-Z / Z-A

**Ganti Theme:**
- Klik icon theme di pojok kanan atas header
- Pilih: Mode Terang / Mode Gelap / Ikuti Sistem
- Preferensi tersimpan otomatis

## 💾 Database

Data siswa disimpan di SQLite table `siswa` dengan kolom:

- `id` (auto-increment primary key)
- `nama` (String)
- `email` (String)

Lihat database dengan **App Inspection** → **Database Inspector** → tab `siswa`.

## 📁 Struktur File

```
com.example.studentapp/
├── data/
│   ├── Siswa.kt              → Entity Room
│   ├── SiswaDao.kt           → Data Access Object
│   └── AppDatabase.kt        → Database configuration
├── ui/
│   ├── theme/
│   │   ├── Theme.kt          → Color scheme & MaterialTheme
│   │   └── ThemeMode.kt      → Enum Light/Dark/System
│   ├── MainScreen.kt         → Halaman utama
│   ├── FormInput.kt          → Form input siswa
│   ├── StudentItem.kt        → Item card siswa
│   ├── EditDialog.kt         → Dialog edit siswa
│   └── DeleteConfirmDialog.kt → Dialog konfirmasi hapus
├── util/
│   └── Validation.kt         → Email validator
├── viewmodel/
│   └── StudentViewModel.kt   → State management + Factory
└── MainActivity.kt
```

## 🎯 Konsep yang Diimplementasikan

- **CRUD Operations** → Create, Read, Update, Delete
- **MVVM Architecture** → Separation of concerns
- **State Hoisting** → State diangkat ke parent composable
- **Reactive UI** → Flow → StateFlow → collectAsState
- **State Management** → `remember`, `mutableStateOf`, `derivedStateOf`
- **Form Validation** → Validasi real-time dengan visual feedback
- **Persistent Storage** → Room Database + SharedPreferences
- **Material Design 3** → Color scheme, typography, components
- **ViewModelFactory** → Dependency injection untuk ViewModel
- **Coroutines** → Database operations di background thread

## 🎓 Pembelajaran

- MVVM Architecture & state management
- Room Database, DAO, dan Flow reactive
- Jetpack Compose UI & composable functions
- Form validation & user feedback
- Kotlin Coroutines & async operations
- ViewModelProvider.Factory pattern
- Theme management & SharedPreferences
- Material Design 3 implementation

<p align="center">
  Dibuat untuk memenuhi tugas <strong>Pemrograman Perangkat Bergerak</strong>
</p>
