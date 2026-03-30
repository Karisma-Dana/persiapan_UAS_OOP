public class Main{
     public String name;
     public int age;
     public char gender;


     Main(){
          this.name = "null";
          this.age = 0;
          this.gender = 'U';
          System.err.println("constructor without parameter");
     }

     Main(String name, int age, char gender){
          this.name = name;
          this.age = age;
          this.gender = gender;
          

     }

     public static void main(String[] args){
          Main budi = new Main("karisma", 18, 'U');

          budi.age = 10;
          System.out.printf("nama budi = %s dengan umur = %d", budi.name, budi.age);

     }


}

