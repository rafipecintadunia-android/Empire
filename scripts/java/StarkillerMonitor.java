import java.net.HttpURLConnection;
import java.net.URL;

public class StarkillerMonitor {
    public static void main(String[] args) {
        String endpoint = args.length > 0 ? args[0] : "http://localhost:1337";
        System.out.println("=== Starkiller Java Environment Monitor ===");
        System.out.println("Java Version : " + System.getProperty("java.version"));
        System.out.println("Target Host  : " + endpoint);

        try {
            URL url = new URL(endpoint);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setConnectTimeout(3000);
            int status = conn.getResponseCode();
            System.out.println("Status HTTP  : " + status);
        } catch (Exception e) {
            System.out.println("Status Koneksi: Offline / Belum dijalankan (" + e.getMessage() + ")");
        }
    }
}
