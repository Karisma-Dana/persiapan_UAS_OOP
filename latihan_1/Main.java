import java.util.Scanner;

public class Main {
    static Scanner input = new Scanner(System.in);

    public static double segitiga(int alas, int tinggi){
        double hasil = 0.5 * alas * tinggi;
        return hasil;
    }

    public static int persegi(int sisi){
        int hasil = sisi * sisi;
        return hasil;
    }

    public static int persegiPanjang(int panjang, int lebar){
        int hasil = panjang * lebar;
        return hasil;
    }
    public static void main(String[] args){
        

        System.out.println("Hello word");
        System.out.print("pilih menu 1-3 = ");
        int choice = input.nextInt();

        switch (choice) {
            case 1:
                System.out.println("pilihan pertama");
                System.out.print("masukan alas = ");
                int alas = input.nextInt();
                System.out.print("masukan tinggi = ");
                int tinggi = input.nextInt();
                double counting = segitiga(alas, tinggi);
                System.out.println(counting);
                break;
            case 2:
                System.out.println("pilihan kedua");
                System.out.print("masukan sisi = ");
                int sisi = input.nextInt();
                int hasil = persegi(sisi);
                System.out.println(hasil);
                break;

            case 3:
                System.out.println("pilihan ketiga");
                System.out.print("masukan panjang = ");
                int panjang = input.nextInt();
                System.out.print("masukan lebar = ");
                int lebar = input.nextInt();
                int hasill = persegiPanjang(panjang, lebar);
                System.out.println(hasill);
                break;
        
            default:
                break;
        }

    }
}
