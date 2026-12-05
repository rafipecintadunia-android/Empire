<div align="center">
  <img src="docs/images/ip_filtering.png" alt="Starkiller Logo" width="180"><br>
  <h1>Starkiller</h1>
  <p>Frontend Web Modern untuk Manajemen Sistem & Integrasi Multi-Platform (VueJS, Python, Java, PowerShell & Fedora Linux).</p>

  <p>
    <a href="LICENSE"><strong>📄 MIT License</strong></a> •
    <a href="CONTRIBUTING.md"><strong>🤝 Contributing</strong></a> •
    <a href="CHANGELOG.md"><strong>📝 Changelog</strong></a> •
    <a href="https://github.com"><strong>👤 @rafipecintadunia-android</strong></a>
  </p>

  <p>
    <code>Vue.js 3</code> • <code>Python 3</code> • <code>Java 17+</code> • <code>PowerShell 7+</code> • <code>Fedora Linux</code>
  </p>
</div>

---

## 📖 Tentang Starkiller

**Starkiller** adalah antarmuka frontend berbasis web yang dibangun menggunakan **VueJS** dan **Vite**, dilengkapi dengan modul utilitas pendukung dalam **Python**, **Java**, **PowerShell**, serta skrip otomatisasi khusus untuk **Fedora Linux**.

---

## ✨ Fitur Utama

* **Process Browser:** Memantau daftar proses dan layanan yang berjalan secara real-time melalui antarmuka web.
* **Modify Module Scripts:** Mengedit dan menyesuaikan konfigurasi skrip langsung dari editor bawaan browser sebelum dijalankan.
* **Enable/Disable Modules:** Mengaktifkan atau menonaktifkan modul secara massal dengan mudah.
* **IP Filtering:** Mengatur daftar izin (*Allow*) dan blokir (*Deny*) alamat IP untuk mengontrol lalu lintas koneksi.
* **Dukungan Utilitas Multi-Bahasa & Fedora:** Dilengkapi skrip diagnostik bawaan untuk **Python**, **Java**, **PowerShell**, serta setup **Fedora (DNF & Systemd)**.

---

## 🐧 Instalasi & Layanan di Fedora Linux

Repositori ini menyediakan skrip otomatisasi khusus untuk **Fedora Workstation / Server** di folder `scripts/fedora/`:

### 1. Instalasi Otomatis Dependensi via DNF
    chmod +x scripts/fedora/setup-fedora.sh
    ./scripts/fedora/setup-fedora.sh

### 2. Menjalankan sebagai Layanan Latar Belakang (Systemd)
    sudo cp scripts/fedora/starkiller-fedora.service /etc/systemd/system/
    sudo systemctl daemon-reload
    sudo systemctl enable --now starkiller-fedora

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
