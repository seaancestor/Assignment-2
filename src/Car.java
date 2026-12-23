
public class Car extends Vehicle {

    private int doors;
    private String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year);

        this.doors = doors;
        this.fuelType = fuelType;
    }

    @Override
    public void startEngine() {
        System.out.println("Car engine starts with a key or button.");
    }

    @Override
    public void stopEngine() {
        System.out.println("Car engine stops.");
    }

    public void displayCarInfo() {
        System.out.println("Doors: " + doors);
        System.out.println("Fuel type: " + fuelType);
    }
}


