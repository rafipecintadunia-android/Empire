#!/bin/bash
cd ~/Empire
pkill -f "empire.py server" 2>/dev/null
sleep 2
nohup .venv/bin/python empire.py server > logs/empire.log 2>&1 &
echo "Nunggu server nyala..."
for i in 1 2 3 4 5 6; do
  sleep 5
  if curl -s http://localhost:1337/ | grep -q "YouTube"; then
    echo "Server NYALA!"
    break
  fi
done
echo "Buka web: http://localhost:1337/"
termux-open-url http://localhost:1337/ 2>/dev/null || xdg-open http://localhost:1337/ 2>/dev/null || echo "Buka manual di browser"
echo "Server jalan di background. Jangan tutup Termux."
tail -f logs/empire.log
