package kamera;
import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;
// ==========================================
// 1. CLASS DEVICE (Induk)
// ==========================================
abstract class Device {
    private String nama;
    private int id;
    private boolean isReady;
    private String brand;
    private double harga;

    Device(int id, String nama, String brand, double harga) {
        this.id = id;
        this.nama = nama;
        this.brand = brand;
        this.harga = harga;
        this.set_status(true);
    }

    public String get_nama() { return nama; }
    public int get_id() { return id; }
    public boolean get_status() { return isReady; }
    public void set_status(boolean status) { this.isReady = status; }
    public String get_brand() { return brand; }
    public double get_hargaSewa() { return harga; }

    public void tampil_info() {
        String status = isReady ? "Tersedia" : "Disewa";
        // Diperbaiki: %i jadi %d, %b jadi %s
        System.out.printf("ID = %d | Brand = %s | Nama = %s | Harga = Rp%.0f | Status = %s", 
                          id, brand, nama, harga, status);
    }
}

// ==========================================
// 2. CLASS KAMERA (Anakan)
// ==========================================
class Kamera extends Device {
    private String sensor;
    private String type;

    // Diperbaiki: Urutan parameter disamakan dengan Device
    Kamera(int id, String nama, String brand, double harga, String sensor, String type) {
        super(id, nama, brand, harga);
        this.sensor = sensor;
        this.type = type;
    }

    @Override
    public void tampil_info() {
        super.tampil_info(); // Memanggil print dari Device
        System.out.printf(" | Sensor = %s | Tipe = %s\n", sensor, type);
    }
}

// ==========================================
// 3. CLASS LENSA (Anakan)
// ==========================================
class Lensa extends Device {
    private int focal_length;
    private double aperture;

    // Diperbaiki: Urutan parameter disamakan dengan Device
    Lensa(int id, String nama, String brand, double harga, int focal_length, double aperture) {
        super(id, nama, brand, harga);
        this.focal_length = focal_length;
        this.aperture = aperture;
    }

    @Override
    public void tampil_info() {
        super.tampil_info(); // Memanggil print dari Device
        // Diperbaiki: %i jadi %d, tipe double pakai %.1f
        System.out.printf(" | Lensa = %dmm f/%.1f\n", focal_length, aperture);
    }
}

// ==========================================
// 4. CLASS TRANSAKSI (Nota Sewa)
// ==========================================
class Transaksi {
    private static int counter = 1;
    private String idTransaksi;
    private List<Device> listSewa;
    private int durasiHari;
    private boolean isSelesai;

    public Transaksi(int durasiHari) {
        this.idTransaksi = "TRX-" + counter++;
        this.listSewa = new ArrayList<>();
        this.durasiHari = durasiHari;
        this.isSelesai = false;
    }

    public void tambahSewa(Device alat) {
        if (alat.get_status() == true) {
            listSewa.add(alat);
            alat.set_status(false);
            System.out.println("-> " + alat.get_nama() + " berhasil masuk keranjang.");
        } else {
            System.out.println("-> GAGAL: " + alat.get_nama() + " sedang tidak tersedia!");
        }
    }

    public void cetakNota() {
        // Diperbaiki: Variabel idTransaksi dan durasiHari ditambahkan ke dalam printf
        System.out.printf("\n=== NOTA SEWA (%s) ===\n", idTransaksi);
        System.out.printf("Durasi: %d hari\n", durasiHari);
        double total = 0;

        for (Device alat : listSewa) {
            System.out.println("- " + alat.get_nama() + " (Rp" + alat.get_hargaSewa() + ")");
            total += alat.get_hargaSewa();
        }
        double grandTotal = total * durasiHari;
        System.out.println("---------------------------------");
        System.out.println("Total Bayar : Rp" + grandTotal);
        System.out.println("Status Nota : " + (isSelesai ? "SELESAI (Barang Kembali)" : "AKTIF (Barang Masih Disewa)"));
        System.out.println("=================================\n");
    }

    public void kembalikanSemuaBarang() {
        if (isSelesai) {
            System.out.println("Transaksi ini sudah diselesaikan sebelumnya.");
            return;
        }

        System.out.println("\n>>> PROSES PENGEMBALIAN BARANG (" + idTransaksi + ") <<<");
        for (Device alat : listSewa) {
            alat.set_status(true); 
            System.out.println("- " + alat.get_nama() + " berhasil dikembalikan.");
        }
        this.isSelesai = true;
        System.out.println("Semua barang pada " + idTransaksi + " telah dikembalikan ke Toko!");
    }
}

// ==========================================
// 5. CLASS TOKO KAMERA (Gudang Data)
// ==========================================
class TokoKamera {
    private List<Device> katalogDevice;
    private List<Transaksi> daftarSewa;

    public TokoKamera() {
        this.katalogDevice = new ArrayList<>();
        this.daftarSewa = new ArrayList<>();
    }

    public void tambahDevice(Device d) {
        katalogDevice.add(d);
        System.out.println("LOG: " + d.get_nama() + " berhasil masuk katalog toko.");
    }

    public void tampilkanBarang() {
        System.out.println("\n=== KATALOG ALAT TOKO KAMERA ===");
        if (katalogDevice.isEmpty()) {
            System.out.println("Katalog masih kosong.");
            return;
        }
        for (Device d : katalogDevice) {
            d.tampil_info();
        }
        System.out.println("================================");
    }

    public void simpanTransaksi(Transaksi t) {
        daftarSewa.add(t);
    }

    public Device cariBarang(int id) {
        for (Device d : katalogDevice) {
            if (d.get_id() == id) {
                return d;
            }
        }
        return null;
    }

    
}

// ==========================================
// 6. CLASS MAIN (Layar / Uji Coba)
// ==========================================


public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // 1. Bangun Toko & Isi Data Awal
        TokoKamera tokoKarisma = new TokoKamera();
        Kamera kamera1 = new Kamera(1, "ZV-E10", "Sony", 150000, "APS-C", "Mirrorless");
        Lensa lensa1 = new Lensa(2, "56mm f1.4", "Sigma", 75000, 56, 1.4);
        tokoKarisma.tambahDevice(kamera1);
        tokoKarisma.tambahDevice(lensa1);

        boolean jalan = true;
        // Variabel untuk menyimpan nota sementara
        Transaksi notaAktif = null; 

        while (jalan) {
            System.out.println("\n=== APLIKASI RENTAL KAMERA ===");
            System.out.println("1. Lihat Katalog Alat");
            System.out.println("2. Sewa Alat (Buat Nota)");
            System.out.println("3. Kembalikan Alat Sewaan");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu (1-4): ");
            
            int pilihan = input.nextInt();
            input.nextLine(); // Bersihkan sisa enter

            switch (pilihan) {
                case 1:
                    tokoKarisma.tampilkanBarang();
                    break;

                case 2:
                    System.out.print("Berapa hari mau sewa? : ");
                    int durasi = input.nextInt();
                    input.nextLine();
                    
                    notaAktif = new Transaksi(durasi);
                    boolean pilihLagi = true;

                    while (pilihLagi) {
                        tokoKarisma.tampilkanBarang();
                        System.out.print("Masukkan ID alat yang mau disewa: ");
                        int idSewa = input.nextInt();
                        input.nextLine();

                        Device alatDitemukan = tokoKarisma.cariBarang(idSewa);
                        
                        if (alatDitemukan != null) {
                            notaAktif.tambahSewa(alatDitemukan);
                        } else {
                            System.out.println("-> ID tidak ditemukan di toko!");
                        }

                        System.out.print("Mau sewa alat lain lagi? (y/n): ");
                        String jwb = input.nextLine();
                        if (jwb.equalsIgnoreCase("n")) {
                            pilihLagi = false;
                        }
                    }

                    // Selesai milih barang, cetak notanya
                    notaAktif.cetakNota();
                    tokoKarisma.simpanTransaksi(notaAktif);
                    break;

                case 3:
                    // Logika sederhana: Kembalikan nota yang baru saja dibuat
                    if (notaAktif != null) {
                        notaAktif.kembalikanSemuaBarang();
                        notaAktif = null; // Kosongkan lagi karena sudah dikembalikan
                    } else {
                        System.out.println("Belum ada transaksi sewa yang sedang aktif!");
                    }
                    break;

                case 4:
                    System.out.println("Keluar dari program. Semangat ngodingnya, Bos!");
                    jalan = false;
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }
        input.close();
    }
}