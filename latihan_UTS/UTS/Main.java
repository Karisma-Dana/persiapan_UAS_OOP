package UTS;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

abstract class Menu{
    private int id;
    private String nama;
    private int calory;
    private double harga;

    public Menu(int id, String nama, int calory, double harga){
        this.id = id;
        this.nama = nama;
        this.calory = calory;
        this.harga = harga;
    }

    public int get_id() { return id; }
    public String get_nama() { return nama; }
    public int get_calory() { return calory; }
    public double get_harga() { return harga; }

    public void tampil_info(){
        // FIX: Menambahkan variabel di akhir printf dan mengubah %d harga menjadi %.0f agar sesuai tipe double
        System.out.printf("\nid = %d  |nama = %s  |calory = %d    |harga = Rp%.0f", id, nama, calory, harga);
    }
}


class Makanan extends Menu{
    private String type;
    private String daging;

    public Makanan(int id, String nama, int calory, double harga, String type, String daging){
        super(id, nama, calory, harga);
        this.type = type;
        this.daging = daging;
    }

    @Override
    public void tampil_info(){
        super.tampil_info(); // FIX: Memanggil tampil_info dari class induk (Menu)
        System.out.printf("  |Type makanan = %s      |Daging = %s", type, daging);
    }
}


class Minuman extends Menu{
    private int suhu;
    private String rasa;

    public Minuman(int id, String nama, int calory, double harga, int suhu, String rasa){
        super(id, nama, calory, harga);
        this.suhu = suhu;
        this.rasa = rasa;
    }

    @Override
    public void tampil_info(){
        super.tampil_info(); // FIX: Memanggil tampil_info dari class induk
        System.out.printf("  |Suhu minuman = %d      |rasa minuman = %s", suhu, rasa);
    }
}

class Transaksi{
    private static int counter = 1;
    private String idTransaksi;
    private List<Menu> pesanan;
    private double diskon;
    private double pajak;
    private double totalAkhir;

    public Transaksi(){
        this.idTransaksi = "TRX-" + counter++;
        this.pesanan = new ArrayList<>();
    }

    public void tambahItem(Menu menu){
        pesanan.add(menu);
    }

    public void prosesHitungan(){
        totalAkhir = 0;
        for(Menu menu: pesanan){
            totalAkhir += menu.get_harga();
        }

        // discount algoritma
        if (totalAkhir > 100000){
            diskon = totalAkhir * 0.10;
        }else{
            diskon = 0;
        }

        pajak = (totalAkhir - diskon) * 0.11;
        totalAkhir = (totalAkhir - diskon) + pajak;
    }

    public double getTotalHarga(){ return totalAkhir; }

    public void cetakStruk(double uangBayar){
        System.out.println("\n====================================");
        System.out.println("          STRUK RESTORAN          ");
        System.out.println("====================================");
        System.out.println("ID Transaksi : " + idTransaksi);
        System.out.println("------------------------------------");
        for (Menu menu : pesanan){
            // FIX: Mengubah %d menjadi %.0f karena get_harga() adalah double
            System.out.printf("%s    -> Rp%.0f\n", menu.get_nama(), menu.get_harga());
        }
        System.out.println("------------------------------------");
        System.out.println("Subtotal     : Rp" + (totalAkhir - pajak + diskon));
        System.out.println("Diskon       : Rp" + diskon);
        System.out.println("Pajak (11%)  : Rp" + pajak);
        System.out.println("Total Akhir  : Rp" + totalAkhir);
        System.out.println("------------------------------------");
        System.out.println("Tunai        : Rp" + uangBayar);
        System.out.println("Kembalian    : Rp" + (uangBayar - totalAkhir));
        System.out.println("====================================\n");
    }

    public String getIdTransaksi(){
        return idTransaksi;
    }
}

class Restoran{
    private List<Menu> katalogMenu;
    private List<Transaksi> transaksi;

    public Restoran(){
        katalogMenu = new ArrayList<>();
        transaksi = new ArrayList<>();
        // data awal
        katalogMenu.add(new Makanan(202, "Martabak", 2000, 20000, "makanan berat", "ayam" ));
        katalogMenu.add(new Minuman(203, "Bear Brand", 200, 10000, 20, "original"));
    }

    public void tambahMenu(Menu m){
        katalogMenu.add(m);
        System.out.println("Menu berhasil ditambahkan!");
    }

    public void tampilkanMenu(){
        if (katalogMenu.isEmpty()){
            System.out.println("Belum ada menu di restoran.");
            return;
        }
        System.out.println("\n==== Daftar Menu ====");
        for (Menu m : katalogMenu){
            m.tampil_info();
        }
        System.out.println(); // enter tambahan agar rapi
    }
    
    // FIX TAMBAHAN: Fungsi ini sangat dibutuhkan untuk mencari menu saat proses pembelian di Main
    public Menu cariMenu(int id) {
        for (Menu m : katalogMenu) {
            if (m.get_id() == id) {
                return m;
            }
        }
        return null; 
    }

    public void simpanTransaksi(Transaksi t){
        transaksi.add(t);
    }

    public void tampilkanRiwayat(){
        if (transaksi.isEmpty()){
            System.out.println("Belum ada transaksi yang pernah terjadi.");
            return;
        }
        System.out.println("\n==== RIWAYAT TRANSAKSI ====");
        for (Transaksi t : transaksi){
            // FIX: Mengubah %d menjadi %.0f karena getTotalHarga() adalah double
            System.out.printf("ID = %s   | Total = Rp %.0f\n", t.getIdTransaksi(), t.getTotalHarga());
        }
    }
}

public class Main {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        Restoran restoran = new Restoran();
        boolean jalan = true;

        while (jalan) {
            System.out.println("\n=== APLIKASI RESTORAN UTS OOP ===");
            System.out.println("1. Tambah Menu");
            System.out.println("2. Tampilkan Menu");
            System.out.println("3. Beli Menu");
            System.out.println("4. Tampilkan Transaksi");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            
            int pilihan = input.nextInt();
            input.nextLine(); // membersihkan newline

            switch (pilihan) {
                case 1:
                    System.out.print("Mau input makanan atau minuman (makanan/minuman)? = ");
                    String inputMenu = input.nextLine();

                    System.out.print("ID menu = ");
                    int id_menu = input.nextInt();
                    input.nextLine();
                    
                    System.out.print("Nama menu = ");
                    String nama = input.nextLine();
                    
                    System.out.print("Kalori menu = ");
                    int calory = input.nextInt();
                    input.nextLine();
                    
                    System.out.print("Harga menu = ");
                    double harga = input.nextDouble();
                    input.nextLine();

                    // FIX: Gunakan .equalsIgnoreCase untuk membandingkan String di Java, bukan "=="
                    if (inputMenu.equalsIgnoreCase("minuman")){
                        System.out.print("Suhu minuman = ");
                        int suhu = input.nextInt();
                        input.nextLine();
                        System.out.print("Rasa minuman = ");
                        String rasa = input.nextLine();
                        
                        restoran.tambahMenu(new Minuman(id_menu, nama, calory, harga, suhu, rasa));
                        
                    } else if (inputMenu.equalsIgnoreCase("makanan")){
                        System.out.print("Tipe makanan (ex: berat/ringan) = ");
                        String typeMakanan = input.nextLine();
                        System.out.print("Jenis Daging = ");
                        String jenisDaging = input.nextLine();
                        
                        restoran.tambahMenu(new Makanan(id_menu, nama, calory, harga, typeMakanan, jenisDaging));
                    } else {
                        System.out.println("Tipe menu tidak dikenali. Gagal menambahkan.");
                    }
                    break;

                case 2:
                    restoran.tampilkanMenu();
                    break;
                    
                case 3:
                    Transaksi notaBaru = new Transaksi();
                    boolean pesanLagi = true;

                    System.out.println("\n--- PROSES PEMESANAN ---");
                    while (pesanLagi) {
                        restoran.tampilkanMenu();
                        System.out.print("\nMasukkan ID Menu yang ingin dipesan: ");
                        int idBeli = input.nextInt();
                        input.nextLine(); 
                        
                        Menu menuKetemu = restoran.cariMenu(idBeli);
                        if (menuKetemu != null) {
                            notaBaru.tambahItem(menuKetemu);
                            System.out.println(menuKetemu.get_nama() + " berhasil masuk pesanan!");
                        } else {
                            System.out.println("Maaf, Menu dengan ID tersebut tidak ditemukan!");
                        }

                        System.out.print("Mau tambah pesanan lagi? (y/n): ");
                        String jwb = input.nextLine();
                        if (jwb.equalsIgnoreCase("n")) {
                            pesanLagi = false;
                        }
                    }

                    // Proses perhitungan total belanja
                    notaBaru.prosesHitungan();
                    
                    if (notaBaru.getTotalHarga() > 0) {
                        System.out.println("\nTotal Pesanan Anda: Rp" + notaBaru.getTotalHarga());

                        double uang = 0;
                        while (uang < notaBaru.getTotalHarga()) {
                            System.out.print("Masukkan Uang Bayar : Rp");
                            uang = input.nextDouble();
                            if (uang < notaBaru.getTotalHarga()) {
                                System.out.println("Uang kurang, Bos! Silakan masukkan nominal yang cukup.");
                            }
                        }
                        input.nextLine(); 

                        notaBaru.cetakStruk(uang);
                        restoran.simpanTransaksi(notaBaru);
                    } else {
                        System.out.println("Pesanan kosong, transaksi dibatalkan.");
                    }
                    break;
                    
                case 4:
                    restoran.tampilkanRiwayat();
                    break;
                    
                case 5:
                    System.out.println("Keluar dari program. Sukses selalu UTS-nya, Bos!");
                    jalan = false;
                    break;
                    
                default:
                    System.out.println("Pilihan tidak valid, silakan coba lagi.");
                    break;
            }
        }
        input.close();
    }
}