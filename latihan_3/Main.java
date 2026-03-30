import java.util.ArrayList;
import java.util.List;

// 1. ABSTRACTION: Menggunakan abstract class sebagai blueprint
abstract class Vehicle {
    // 2. ENCAPSULATION: Field diproteksi agar tidak diakses sembarangan
    private String brand;
    private String model;
    private double basePricePerDay;

    public Vehicle(String brand, String model, double basePricePerDay) {
        this.brand = brand;
        this.model = model;
        this.basePricePerDay = basePricePerDay;
    }

    // Getter & Setter (Bagian dari Enkapsulasi)
    public String getBrand() { return brand; }
    public double getBasePricePerDay() { return basePricePerDay; }

    // Abstract method: Setiap anak kelas WAJIB mengimplementasikan ini
    public abstract double calculateTotalRent(int days);

    public void displayInfo() {
        System.out.println(brand + " " + model + " [Base Price: $" + basePricePerDay + "]");
    }
}

// 3. INHERITANCE: FamilyCar mewarisi Vehicle
class FamilyCar extends Vehicle {
    private int passengerCapacity;

    public FamilyCar(String brand, String model, double basePrice, int capacity) {
        super(brand, model, basePrice);
        this.passengerCapacity = capacity;
    }

    @Override
    public double calculateTotalRent(int days) {
        // SEKARANG DIGUNAKAN: Ada biaya tambahan $2 per kapasitas kursi
        double capacitySurcharge = passengerCapacity * 2;
        double total = (getBasePricePerDay() + capacitySurcharge) * days;
        
        if (days > 5) total *= 0.9; // Diskon tetap berlaku
        return total;
    }

    // Menambah Override untuk menampilkan kapasitas agar variabel terpakai
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Capacity: " + passengerCapacity + " seats (Family Class)");
    }
}

// 3. INHERITANCE: SuperCar juga mewarisi Vehicle
class SuperCar extends Vehicle {
    private double luxuryTax; // Biaya tambahan kemewahan

    public SuperCar(String brand, String model, double basePrice, double tax) {
        super(brand, model, basePrice);
        this.luxuryTax = tax;
    }

    @Override
    public double calculateTotalRent(int days) {
        // Logika: Supercar ada pajak tambahan flat
        return (getBasePricePerDay() * days) + luxuryTax;
    }
}

// 4. POLYMORPHISM & MANAGEMENT
class RentalSystem {
    private List<Vehicle> fleet = new ArrayList<>();

    public void addVehicle(Vehicle v) {
        fleet.add(v);
    }

    public void printInvoice(int days) {
        System.out.println("--- RENTAL INVOICE ---");
        for (Vehicle v : fleet) {
            // POLYMORPHISM: v bisa berupa FamilyCar atau SuperCar
            // Java tahu method mana yang harus dipanggil secara otomatis (Dynamic Binding)
            v.displayInfo();
            System.out.println("Rental Duration: " + days + " days");
            System.out.println("Total Cost: $" + v.calculateTotalRent(days));
            System.out.println("----------------------");
        }
    }
}

// MAIN CLASS
public class Main {
    public static void main(String[] args) {
        RentalSystem myRental = new RentalSystem();

        // Membuat objek dari subclass tapi disimpan dalam tipe parent (Polymorphism)
        Vehicle car1 = new FamilyCar("Toyota", "Avanza", 50, 7);
        Vehicle car2 = new SuperCar("Ferrari", "488 Pista", 1500, 500);
        Vehicle car3 = new FamilyCar("Honda", "Odyssey", 80, 8);

        myRental.addVehicle(car1);
        myRental.addVehicle(car2);
        myRental.addVehicle(car3);

        // Jalankan simulasi untuk 7 hari
        myRental.printInvoice(7);
    }
}