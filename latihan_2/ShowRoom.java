public class ShowRoom {
    public String car;
    public int yearDate;
    public int capacity;

    ShowRoom(){
        this.car = "null";
        this.yearDate = 0;
        this.capacity = 0;
    }

    ShowRoom(String car, int yearDate, int capacity){
        this.car = car;
        this.yearDate = yearDate;
        this.capacity = capacity;
        
    }

    public void getinfo(){
        System.err.printf("car = %s yeardate = %d capacity = %i", this.car, this.yearDate, this.capacity);
    }

    public void changeCar(String newCar){
        this.car = newCar;
    }

}
