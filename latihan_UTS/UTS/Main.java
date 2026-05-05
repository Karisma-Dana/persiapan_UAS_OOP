package UTS;

import java.util.ArrayList;
import java.util.List;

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

    public int get_id() { return id;};
    public String get_nama() { return nama;};
    public int get_calory() {return calory;};
    public double get_harga() { return harga;};


    public void tampil_info(){
        System.out.printf("\nid = %d  |nama = %s  |calory = %d    |harga = %d");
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
        System.out.printf("\nType makanan = %s      |Daging = %s");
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
        System.out.printf("\nSuhu minuman = %d      |rasa minuman = %s");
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


        //discount algotirma
        if (totalAkhir > 100000){
            diskon = totalAkhir * 0.10;
        }else{
            diskon = 0;
        }

        pajak = (totalAkhir - diskon) * 0.11;

        totalAkhir = (totalAkhir - diskon) + pajak;
    }

    public double getTotalHarga(){ return totalAkhir;};

    public void cetakStruk(double uangBayar){
        System.out.println("\n====================================");
        System.out.println("          STRUK RESTORAN          ");
        System.out.println("====================================");
        System.out.println("ID Transaksi : " + idTransaksi);
        System.out.println("------------------------------------");
        for (Menu menu : pesanan){
            System.out.printf("nama = %s    -> %d", menu.get_nama(), menu.get_harga());
        }
        System.out.println("------------------------------------");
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
        katalogMenu.add(new Minuman(203, "bear", 200, 100000, 20, "strobery"));

    }

    public void tambahMenu(Menu m){
        katalogMenu.add(m);
        System.out.println("Menu berhasil ditambahkan!");
    }

    public void tampilkanMenu(){
        if (katalogMenu.isEmpty()){
            System.out.println("Belum ada menu di toko.");
            return;
        }
        System.out.println("====Daftar menu =====");
        for (Menu m : katalogMenu){
            m.tampil_info();
        }
    }

    

    


}














