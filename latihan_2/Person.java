import java.util.Scanner;

public class Person {
    static Scanner input = new Scanner(System.in);
    public static void main(String[] args){
        Main budi = new Main();
        Main[] chPersons = new Main[2];

        for(int i = 0; i<chPersons.length; i++){
            System.out.println("masukan nama ke " + i + "=");
            chPersons[i].name = input.nextLine();
            System.out.println("masukan age ke " + i + "=");
            chPersons[i].age = input.nextInt();
            System.out.printf("masukan gender ke %i = ", i);
            chPersons[i].gender = input.next().charAt(0);


        }

        for(int i = 0; i < chPersons.length; i++){
            chPersons[i].getinfo();
        }
        
    }
}
