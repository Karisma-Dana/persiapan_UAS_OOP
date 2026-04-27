import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// ==========================================
// 1. CLASS BARU: SEPATU (Aggregation)
// ==========================================
class Sepatu {
    private String merk;
    private String tipe;
    private double totalJarakKM; // Melacak umur sepatu

    public Sepatu(String merk, String tipe) {
        this.merk = merk;
        this.tipe = tipe;
        this.totalJarakKM = 0.0;
    }

    public void tambahJarak(double km) {
        this.totalJarakKM += km;
    }

    public String getInfoSepatu() {
        return merk + " " + tipe + " (Mileage: " + totalJarakKM + " KM)";
    }
}

// ==========================================
// 2. BASE CLASSES (Abstraksi & Pewarisan)
// ==========================================
abstract class Latihan {
    private String tanggal;
    protected int durasiMenit;

    public Latihan(String tanggal, int durasiMenit) {
        this.tanggal = tanggal;
        this.durasiMenit = durasiMenit;
    }

    public abstract String hitungIntensitas();

    public void getDetail() {
        System.out.print("Tanggal: " + tanggal + " | Durasi: " + durasiMenit + " mnt");
    }
}

class Lari extends Latihan {
    private double jarakKM;
    private double pace;
    private Sepatu gear; // Aggregation: Sesi lari ini menggunakan sepatu tertentu

    public Lari(String tanggal, int durasiMenit, double jarakKM, double pace, Sepatu gear) {
        super(tanggal, durasiMenit);
        this.jarakKM = jarakKM;
        this.pace = pace;
        this.gear = gear;
        
        // Polimorfisme & Interaksi antar objek: Saat lari dibuat, jarak sepatu otomatis nambah!
        if(this.gear != null) {
            this.gear.tambahJarak(jarakKM);
        }
    }

    @Override
    public String hitungIntensitas() {
        if (pace <= 5.0) return "Tinggi (Speed)";
        else if (pace <= 6.5) return "Sedang (Tempo)";
        else return "Rendah (Easy/Zone 2)";
    }

    @Override
    public void getDetail() {
        System.out.print("[Lari] ");
        super.getDetail();
        System.out.println(" | Jarak: " + jarakKM + " KM | Pace: " + pace + " | Sepatu: " + gear.getInfoSepatu());
    }
}

class RencanaLatihan {
    private String namaRencana;
    private List<Latihan> daftarLatihan;

    public RencanaLatihan(String namaRencana) {
        this.namaRencana = namaRencana;
        this.daftarLatihan = new ArrayList<>();
    }

    public void tambahLatihan(Latihan l) {
        daftarLatihan.add(l);
        System.out.println(">> Sesi latihan berhasil ditambahkan ke jadwal!\n");
    }

    public void cetakRencana() {
        System.out.println("\n=== JADWAL: " + namaRencana.toUpperCase() + " ===");
        if (daftarLatihan.isEmpty()) {
            System.out.println("Belum ada jadwal latihan.");
        } else {
            for (int i = 0; i < daftarLatihan.size(); i++) {
                System.out.print((i + 1) + ". ");
                daftarLatihan.get(i).getDetail();
            }
        }
        System.out.println("==================================================\n");
    }
}

class Atlet {
    private String nama;
    private Sepatu sepatuUtama;
    private RencanaLatihan rencana;

    public Atlet(String nama, Sepatu sepatuUtama, String target) {
        this.nama = nama;
        this.sepatuUtama = sepatuUtama;
        this.rencana = new RencanaLatihan(target);
    }

    public Sepatu getSepatuUtama() {
        return sepatuUtama;
    }

    public RencanaLatihan getRencana() {
        return rencana;
    }

    public void tampilkanProfil() {
        System.out.println("\n--- PROFIL ATLET ---");
        System.out.println("Nama    : " + nama);
        System.out.println("Gear    : " + sepatuUtama.getInfoSepatu());
        System.out.println("--------------------\n");
    }
}

// ==========================================
// 3. MAIN CLASS DENGAN MENU INTERAKTIF
// ==========================================
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Inisialisasi Data Default Bos
        Sepatu sepatuKarisma = new Sepatu("Ortus", "Hyperglide");
        Atlet karisma = new Atlet("Karisma", sepatuKarisma, "Persiapan Half Marathon 21.1K");

        boolean isRunning = true;

        System.out.println("Selamat datang di Sistem Manajemen Latihan Marathon!");

        // Looping Menu Interaktif
        while (isRunning) {
            System.out.println("=== MAIN MENU ===");
            System.out.println("1. Lihat Profil Atlet");
            System.out.println("2. Lihat Jadwal Latihan");
            System.out.println("3. Tambah Sesi Lari Baru");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu (1-4): ");
            
            String pilihan = scanner.nextLine();

            switch (pilihan) {
                case "1":
                    karisma.tampilkanProfil();
                    break;
                
                case "2":
                    karisma.getRencana().cetakRencana();
                    break;
                
                case "3":
                    System.out.println("\n--- INPUT SESI LARI ---");
                    System.out.print("Masukkan Tanggal (cth: 12 April): ");
                    String tgl = scanner.nextLine();
                    
                    System.out.print("Masukkan Durasi (menit): ");
                    int durasi = Integer.parseInt(scanner.nextLine());
                    
                    System.out.print("Masukkan Jarak (KM): ");
                    double jarak = Double.parseDouble(scanner.nextLine());
                    
                    System.out.print("Masukkan Pace Rata-rata (cth: 6.5): ");
                    double pace = Double.parseDouble(scanner.nextLine());

                    // Membuat objek lari baru dan memasukkannya ke rencana atlet
                    Lari sesiLariBaru = new Lari(tgl, durasi, jarak, pace, karisma.getSepatuUtama());
                    karisma.getRencana().tambahLatihan(sesiLariBaru);
                    break;

                case "4":
                    System.out.println("Menyimpan data... Sampai jumpa di lintasan lari, Bos!");
                    isRunning = false; // Mematikan loop
                    break;

                default:
                    System.out.println("Pilihan tidak valid. Silakan coba lagi.\n");
            }
        }
        
        scanner.close(); // Praktik yang baik: menutup scanner setelah selesai digunakan
    }
}