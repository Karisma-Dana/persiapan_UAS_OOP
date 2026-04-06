package kuis;
import java.util.ArrayList;
import java.util.Scanner;

abstract class Product{
    protected String name;
    private double price;

    // setter 
    public Product(String name, double price){
        this.name = name;
        this.price = price;
    }
    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public double getPrice(){
        return price;
    } 

    public void setPrice(double price){
        this.price = price;
    }

    public abstract void showDetail();
}


class Coffee extends Product{
    private String type;
    private int cafein;

    public Coffee(String name, double price, String type, int cafein){
        super(name, price);
        this.type = type;
        this.cafein = cafein;
    }

    public void showDetail(){
        System.out.println("DETAIL INFORMATION ABOUT THE COFFEE");
        System.out.printf("Name = %s\n", name );
        System.out.printf("Type = %s\n", type);
        System.out.printf("Cafein = %d\n", cafein);
        System.out.printf("Price = %.2f\n", getPrice());
    }

}

class Food extends Product{
    private boolean isHot;
    private double calorie;

    public Food(String name, double price, boolean isHot, double calorie){
        super(name, price);
        this.isHot = isHot;
        this.calorie = calorie;
    }

    public void showDetail(){
        System.out.println("DETAIL INFORMATION ABOUT THE COFFEE");
        System.out.printf("Name = %s\n", name );
        System.out.printf("Type = %b\n", isHot);
        System.out.printf("Cafein = %d\n", calorie);
        System.out.printf("Price = %.2f\n", getPrice());
    }

    

}


public class Main {

    public static void main(String[] args){
        ArrayList<Product> product = new ArrayList<>();
        Scanner scanInput = new Scanner(System.in);
        int homeInput;

        boolean loop = true;
        while (loop) {
            System.out.println(" WELCOME TO THE PROGRAMM ");
            System.out.println("===== Karisma Cafe =====");
            System.out.print("1. Add menu coffee\n2. Add menu food\n3. show keranjang\n4. out of programm");
            System.out.print("input your choise = ");
            homeInput = scanInput.nextInt();

            switch (homeInput) {
                case 1:
                    System.out.print("\n masukan jumlah kopi yang akan dimasukan : ");
                    int inputCoffee = scanInput.nextInt();
                    scanInput.nextLine();
                    for (int i = 0; i < inputCoffee; i++){
                        System.out.printf("\n\n%d DATA COFFE 1 ", (i + 1));
                        System.out.print("\nNama coffee = ");
                        String nameCoffe = scanInput.nextLine();
                        System.out.print("\nHarga coffee = ");
                        double price = scanInput.nextDouble();
                        scanInput.nextLine();
                        System.out.print("\nType coffee = ");
                        String coffeeType = scanInput.nextLine();
                        System.out.print("\nCafein levels = ");
                        int cafeinLevel = scanInput.nextInt();
                        scanInput.nextLine();
                        product.add(new Coffee(nameCoffe, price, coffeeType, cafeinLevel) );


                    }
                    
                    break;

                case 2:

                    break;

                case 3:
                    for (Product p :product){
                        p.showDetail();
                        System.out.println("___________________");
                    }

                    break;

                case 4:

                    loop = false;
                    break;
            
                default:
                    break;
            }



        }
        scanInput.close();

    }
    
    
}
