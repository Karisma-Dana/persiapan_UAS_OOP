package notifikasi;

import java.util.ArrayList;
import java.util.List;

// ========================================================
// 1. ABSTRACTION (Abstraksi)
// Membuat cetak biru dasar yang tidak bisa di-instansiasi langsung.
// ========================================================
abstract class SaluranNotifikasi {
    
    // ========================================================
    // 2. ENCAPSULATION (Enkapsulasi)
    // Menyembunyikan data (private) dan memberikan akses via getter/setter.
    // ========================================================
    private String namaPenerima;
    private String kontakTujuan;

    public SaluranNotifikasi(String namaPenerima, String kontakTujuan) {
        this.namaPenerima = namaPenerima;
        setKontakTujuan(kontakTujuan); // Memanggil setter untuk validasi
    }

    public String getNamaPenerima() {
        return namaPenerima;
    }

    public String getKontakTujuan() {
        return kontakTujuan;
    }

    // Logika validasi disembunyikan di dalam setter
    public void setKontakTujuan(String kontakTujuan) {
        if (kontakTujuan == null || kontakTujuan.trim().isEmpty()) {
            throw new IllegalArgumentException("Kontak tujuan tidak boleh kosong!");
        }
        this.kontakTujuan = kontakTujuan;
    }

    // Abstract method: Aturan wajib yang harus ada di setiap kelas turunan
    public abstract void kirimPesan(String isiPesan);
}

// ========================================================
// 3. INHERITANCE (Pewarisan)
// Kelas NotifikasiEmail mewarisi semua sifat dari SaluranNotifikasi.
// ========================================================
class NotifikasiEmail extends SaluranNotifikasi {

    public NotifikasiEmail(String namaPenerima, String emailTujuan) {
        super(namaPenerima, emailTujuan);
    }

    // ========================================================
    // 4. POLYMORPHISM (Polimorfisme - Overriding)
    // Cara kerja metode ini berbeda dari WhatsApp nantinya.
    // ========================================================
    @Override
    public void kirimPesan(String isiPesan) {
        System.out.println("📧 [EMAIL] Menghubungkan ke SMTP Server...");
        System.out.println("   Kepada : " + getNamaPenerima() + " <" + getKontakTujuan() + ">");
        System.out.println("   Pesan  : " + isiPesan);
        System.out.println("   Status : ✅ Email berhasil dikirim!\n");
    }
}

// ========================================================
// 3. INHERITANCE (Pewarisan)
// Kelas NotifikasiWhatsApp juga mewarisi SaluranNotifikasi.
// ========================================================
class NotifikasiWhatsApp extends SaluranNotifikasi {

    public NotifikasiWhatsApp(String namaPenerima, String nomorWA) {
        super(namaPenerima, nomorWA);
    }

    // ========================================================
    // 4. POLYMORPHISM (Polimorfisme - Overriding)
    // ========================================================
    @Override
    public void kirimPesan(String isiPesan) {
        System.out.println("💬 [WHATSAPP] Menghubungi API Meta...");
        System.out.println("   Kepada : " + getNamaPenerima() + " (WA: " + getKontakTujuan() + ")");
        System.out.println("   Pesan  : " + isiPesan);
        System.out.println("   Status : ✅ Pesan WA berhasil dikirim!\n");
    }
}

// Kelas Layanan untuk menampung (Agregasi) dan mengeksekusi saluran
class LayananPemberitahuan {
    private List<SaluranNotifikasi> daftarSaluran;

    public LayananPemberitahuan() {
        this.daftarSaluran = new ArrayList<>();
    }

    public void tambahSaluran(SaluranNotifikasi saluran) {
        daftarSaluran.add(saluran);
    }

    public void broadcastPesan(String isiPesan) {
        System.out.println("📢 === MEMULAI BROADCAST PESAN ===");
        
        for (SaluranNotifikasi saluran : daftarSaluran) {
            // Polimorfisme in action:
            // Sistem tidak mempedulikan apakah ini Email atau WA,
            // ia hanya memanggil metode kirimPesan() dan membiarkan
            // masing-masing objek menangani caranya sendiri.
            saluran.kirimPesan(isiPesan);
        }
        
        System.out.println("🏁 === BROADCAST SELESAI ===");
    }
}

// Kelas Publik Utama (Harus bernama Main.java)
public class Main {
    public static void main(String[] args) {
        // 1. Inisiasi sistem layanan
        LayananPemberitahuan layanan = new LayananPemberitahuan();

        // 2. Buat objek-objek saluran (Polymorphism: Child disamarkan sebagai Parent)
        SaluranNotifikasi notifEmail = new NotifikasiEmail("Boss Karisma", "karisma@undiksha.ac.id");
        SaluranNotifikasi notifWA = new NotifikasiWhatsApp("Boss Karisma", "+628123456789");

        // 3. Daftarkan saluran ke dalam sistem
        layanan.tambahSaluran(notifEmail);
        layanan.tambahSaluran(notifWA);

        // 4. Eksekusi pengiriman massal
        // Bayangkan pesan ini dikirim dari skrip otomatis saat server NAS berjalan
        layanan.broadcastPesan("Halo! Home Server NAS Ubuntu Anda berhasil di-setup dan SSH siap diakses.");
    }
}