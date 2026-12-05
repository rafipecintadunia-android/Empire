import urllib.request
import json
import sys

def check_api_status(url="http://localhost:1337/api/version"):
    print(f"[*] Memeriksa koneksi ke API Starkiller/Empire di {url}...")
    try:
        with urllib.request.urlopen(url, timeout=5) as response:
            data = response.read().decode('utf-8')
            print("[+] API Aktif:", data)
    except Exception as e:
        print(f"[-] Tidak dapat terhubung ke server API: {e}")

if __name__ == "__main__":
    target = sys.argv[1] if len(sys.argv) > 1 else "http://localhost:1337/api/version"
    check_api_status(target)
