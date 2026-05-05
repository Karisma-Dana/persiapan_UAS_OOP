package barang;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


class Barang {
    private String kode;
    private String nama;
    private double harga;

    public Barang(String kode, String nama, double harga) {
        this.kode = kode;
        this.nama = nama;
        this.harga = harga;
    }

    public String getKode() { return kode; }
    public String getNama() { return nama; }
    public double getHarga() { return harga; }

    public void tampilInfo() {
        System.out.println(kode + " | " + nama + " | Rp" + harga);
    }
}


class ItemBeli {
    private Barang barang;
    private int jumlah;
    private double subtotalItem;

    public ItemBeli(Barang barang, int jumlah) {
        this.barang = barang;
        this.jumlah = jumlah;
        this.subtotalItem = barang.getHarga() * jumlah;
    }

    public Barang getBarang() { return barang; }
    public int getJumlah() { return jumlah; }
    public double getSubtotalItem() { return subtotalItem; }
}


class Transaksi {
    private static int counter = 1;
    private String idTransaksi;
    private List<ItemBeli> keranjang;
    private double subtotal;
    private double diskon;
    private double pajak;
    private double totalAkhir;

    public Transaksi() {
        this.idTransaksi = "TRX-" + counter++;
        this.keranjang = new ArrayList<>();
    }

    public void tambahItem(ItemBeli item) {
        keranjang.add(item);
    }

    public void prosesHitungan() {
        subtotal = 0;
        for (ItemBeli item : keranjang) {
            subtotal += item.getSubtotalItem();
        }

        // Diskon 10% jika belanja di atas Rp 100.000
        if (subtotal > 100000) {
            diskon = subtotal * 0.10;
        } else {
            diskon = 0;
        }

        // Pajak 11% dari harga setelah diskon
        pajak = (subtotal - diskon) * 0.11;
        
        // Total yang harus dibayar
        totalAkhir = (subtotal - diskon) + pajak;
    }

    public double getTotalAkhir() {
        return totalAkhir;
    }

    public void cetakStruk(double uangBayar) {
        System.out.println("\n====================================");
        System.out.println("          STRUK MINIMARKET          ");
        System.out.println("====================================");
        System.out.println("ID Transaksi : " + idTransaksi);
        System.out.println("------------------------------------");
        for (ItemBeli item : keranjang) {
            System.out.println(item.getBarang().getNama() + " x" + item.getJumlah());
            System.out.println("  Rp" + item.getBarang().getHarga() + " -> Rp" + item.getSubtotalItem());
        }
        System.out.println("------------------------------------");
        System.out.println("Subtotal     : Rp" + subtotal);
        System.out.println("Diskon       : Rp" + diskon);
        System.out.println("Pajak (11%)  : Rp" + pajak);
        System.out.println("Total Akhir  : Rp" + totalAkhir);
        System.out.println("------------------------------------");
        System.out.println("Tunai        : Rp" + uangBayar);
        System.out.println("Kembalian    : Rp" + (uangBayar - totalAkhir));
        System.out.println("====================================\n");
    }

    public String getIdTransaksi() {
        return idTransaksi;
    }
}


class Minimarket {
    private List<Barang> katalogBarang;
    private List<Transaksi> riwayatTransaksi;

    public Minimarket() {
        katalogBarang = new ArrayList<>();
        riwayatTransaksi = new ArrayList<>();
        
        // Data awal
        katalogBarang.add(new Barang("B01", "Kopi Hitam", 5000));
        katalogBarang.add(new Barang("B02", "Mie Goreng", 3500));
        katalogBarang.add(new Barang("B03", "Susu Kotak", 7000));
    }

    public void tambahBarang(Barang b) {
        katalogBarang.add(b);
        System.out.println("Barang berhasil ditambahkan!");
    }

    public void tampilkanBarang() {
        if (katalogBarang.isEmpty()) {
            System.out.println("Belum ada barang di toko.");
            return;
        }
        System.out.println("\n--- DAFTAR BARANG ---");
        for (Barang b : katalogBarang) {
            b.tampilInfo();
        }
    }

    public Barang cariBarang(String kode) {
        for (Barang b : katalogBarang) {
            if (b.getKode().equalsIgnoreCase(kode)) {
                return b;
            }
        }
        return null; 
    }

    public void simpanTransaksi(Transaksi t) {
        riwayatTransaksi.add(t);
    }111111111111111111111111

    public void tampilkanRiwayat() {
        if (riwayatTransaksi.isEmpty()) {
            System.out.println("Belum ada transaksi.");
            return;
        }
        System.out.println("\n--- RIWAYAT TRANSAKSI ---");
        for (Transaksi t : riwayatTransaksi) {
            System.out.println("ID: " + t.getIdTransaksi() + " | Total: Rp" + t.getTotalAkhir());
        }
    }
}


public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Minimarket toko = new Minimarket();
        boolean jalan = true;

        while (jalan) {
            System.out.println("\n=== APLIKASI KASIR UTS OOP ===");
            System.out.println("1. Tambah Barang");
            System.out.println("2. Tampilkan Barang");
            System.out.println("3. Beli Barang");
            System.out.println("4. Tampilkan Transaksi");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            
            int pilihan = input.nextInt();
            input.nextLine(); // membersihkan newline

            switch (pilihan) {
                case 1:
                    System.out.print("Kode Barang : ");
                    String kode = input.nextLine();
                    System.out.print("Nama Barang : ");
                    String nama = input.nextLine();
                    System.out.print("Harga       : ");
                    double harga = input.nextDouble();
                    toko.tambahBarang(new Barang(kode, nama, harga));
                    break;

                case 2:
                    toko.tampilkanBarang();
                    break;

                case 3:
                    Transaksi notaBaru = new Transaksi();
                    boolean belanjaLagi = true;

                    System.out.println("\n--- PROSES PEMBELIAN ---");
                    while (belanjaLagi) {
                        toko.tampilkanBarang();
                        System.out.print("Masukkan Kode Barang yang dibeli: ");
                        String kodeBeli = input.nextLine();
                        
                        Barang barangKetemu = toko.cariBarang(kodeBeli);
                        if (barangKetemu != null) {
                            System.out.print("Beli berapa jumlahnya? : ");
                            int jumlah = input.nextInt();
                            input.nextLine(); 

                            ItemBeli item = new ItemBeli(barangKetemu, jumlah);
                            notaBaru.tambahItem(item);
                            System.out.println(barangKetemu.getNama() + " masuk keranjang!");
                        } else {
                            System.out.println("Barang tidak ditemukan!");
                        }

                        System.out.print("Mau tambah barang lagi? (y/n): ");
                        String jwb = input.nextLine();
                        if (jwb.equalsIgnoreCase("n")) {
                            belanjaLagi = false;
                        }
                    }

                    if (notaBaru.getTotalAkhir() == 0 && notaBaru.getIdTransaksi() != null) {
                        notaBaru.prosesHitungan();
                    }
                    System.out.println("\nTotal Belanja Anda: Rp" + notaBaru.getTotalAkhir());

                    double uang = 0;
                    while (uang < notaBaru.getTotalAkhir()) {
                        System.out.print("Masukkan Uang Bayar : Rp");
                        uang = input.nextDouble();
                        if (uang < notaBaru.getTotalAkhir()) {
                            System.out.println("Uang kurang, Bos! Silakan bayar yang pas.");
                        }
                    }
                    input.nextLine(); 

                    notaBaru.cetakStruk(uang);
                    toko.simpanTransaksi(notaBaru);
                    break;

                case 4:
                    toko.tampilkanRiwayat();
                    break;

                case 5:
                    System.out.println("Keluar program. Semoga UTS-nya dapet A, Bos!");
                    jalan = false;
                    break;

                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }
        input.close();
    }
}
