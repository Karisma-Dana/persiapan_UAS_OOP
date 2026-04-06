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
        System.out.printf("Name = %s", name );
        System.out.printf("Type = %s", type);
        System.out.printf("Cafein = %i", cafein);
        System.out.printf("Price = %d", getPrice());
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
        System.out.printf("Name = %s", name );
        System.out.printf("Type = %b", isHot);
        System.out.printf("Cafein = %d", calorie);
        System.out.printf("Price = %d", getPrice());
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
                    
                    break;

                case 2:

                    break;

                case 3:

                    break;

                case 4:

                    loop = false;
                    break;
            
                default:
                    break;
            }



        }

    }
    
    
}
