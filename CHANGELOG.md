#!/bin/bash
# Starkiller - Installer Terbaru v2026.12.06
# Support: Fedora Linux + Systemd

set -e
PROJECT_NAME="starkiller"
INSTALL_DIR="$HOME/$PROJECT_NAME"

echo "=== Starkiller Installer Terbaru ==="

# 1. Cek OS
if [ -f /etc/fedora-release ]; then
  echo "[+] Terdeteksi Fedora Linux"
  sudo dnf update -y
  sudo dnf install -y python3 java git powershell nodejs npm
else
  echo "[!] Bukan Fedora, skip DNF. Install manual dependency ya."
fi

# 2. Cek File Skrip Terbaru
echo "[+] Cek skrip utilitas..."
[ -f "scripts/python/starkiller_check.py" ] && python3 scripts/python/starkiller_check.py || echo "[-] Python check tidak ditemukan"
[ -f "scripts/java/StarkillerMonitor.java" ] && javac scripts/java/StarkillerMonitor.java && echo "[+] Java Monitor OK" || echo "[-] Java Monitor tidak ditemukan"
[ -f "scripts/powershell/Invoke-Starkiller.ps1" ] && echo "[+] PowerShell script ditemukan" || echo "[-] PowerShell script tidak ditemukan"

# 3. Setup VueJS & Vite (dari changelog 2026-12-05)
if [ -f "package.json" ]; then
  echo "[+] Install frontend VueJS..."
  npm install
  npm run build
fi

# 4. Setup Systemd Service untuk Fedora
echo "[+] Buat service Systemd..."
sudo tee /etc/systemd/system/starkiller.service > /dev/null <<EOF
[Unit]
Description=Starkiller Service
After=network.target

[Service]
Type=simple
User=$USER
WorkingDirectory=$PWD
ExecStart=/usr/bin/python3 scripts/python/starkiller_check.py
Restart=always

[Install]
WantedBy=multi-user.target
EOF

sudo systemctl daemon-reload
sudo systemctl enable starkiller.service
sudo systemctl start starkiller.service

echo "[✓] Selesai! Service jalan: sudo systemctl status starkiller.service"
