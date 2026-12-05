<div align="center">
  <h1>Starkiller</h1>
  <p>Frontend Web Modern untuk Manajemen Sistem & Integrasi Multi-Bahasa (VueJS, Python, Java, PowerShell).</p>

  <p>
    <a href="https://github.com">
      <img src="https://shields.io" alt="License">
    </a>
    <a href="https://github.com">
      <img src="https://shields.io" alt="Contributing">
    </a>
    <img src="https://shields.io" alt="VueJS">
    <img src="https://shields.io" alt="Python">
    <img src="https://shields.io" alt="Java">
    <img src="https://shields.io" alt="PowerShell">
    <a href="https://github.com">
      <img src="https://shields.io" alt="Follow">
    </a>
  </p>
</div>

---

## 📖 Tentang Starkiller

**Starkiller** adalah antarmuka frontend berbasis web yang dibangun menggunakan **VueJS** dan **Vite**, dilengkapi dengan modul utilitas pendukung dalam **Python**, **Java**, dan **PowerShell** untuk memudahkan pemantauan serta otomatisasi alur kerja.

---

## ✨ Fitur Utama

* **Process Browser:** Memantau daftar proses dan layanan yang berjalan secara real-time melalui antarmuka web.
* **Modify Module Scripts:** Mengedit dan menyesuaikan konfigurasi skrip langsung dari editor bawaan browser sebelum dijalankan.
* **Enable/Disable Modules:** Mengaktifkan atau menonaktifkan modul secara massal dengan mudah.
* **IP Filtering:** Mengatur daftar izin (*Allow*) dan blokir (*Deny*) alamat IP untuk mengontrol lalu lintas koneksi.
* **Dukungan Utilitas Multi-Bahasa:** Dilengkapi skrip diagnostik bawaan untuk **Python**, **Java**, dan **PowerShell**.

---

## 🛠️ Build dan Jalankan Frontend (VueJS)

### Prasyarat
* **Node.js** 22+
* **pnpm** 11+

### Instalasi Dependensi
    pnpm install

### Compile & Hot-Reload untuk Pengembangan
    pnpm dev

### Compile & Minify untuk Produksi
    pnpm build

### Menjalankan End-to-End Tests
    pnpm test:e2e

---

## 🧩 Menjalankan Utilitas Multi-Bahasa

Repositori ini menyediakan skrip diagnostik di dalam folder `scripts/`:

### 1. Python
    python3 scripts/python/starkiller_check.py

### 2. Java
    javac scripts/java/StarkillerMonitor.java
    java -cp scripts/java StarkillerMonitor

### 3. PowerShell
    pwsh -File scripts/powershell/Invoke-StarkillerDiag.ps1

---

## 📝 Changelog

Detail perubahan untuk setiap rilis didokumentasikan di file [CHANGELOG.md](CHANGELOG.md).

## 📄 Lisensi

Proyek ini dilisensikan di bawah [MIT License](LICENSE) - Copyright (c) 2026 **rafipecintadunia-android**.
