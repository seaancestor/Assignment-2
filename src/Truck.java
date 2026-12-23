
public class Truck extends Vehicle {

    private double capacity;
    private int numAxles;

    public Truck(String brand, int year, double capacity, int numAxles) {
        super(brand, year);

        this.capacity = capacity;
        this.numAxles = numAxles;
    }

    @Override
    public void startEngine() {
        System.out.println("Truck diesel engine starts.");
    }

    @Override
    public void stopEngine() {
        System.out.println("Truck engine stops.");
    }

    public void displayTruckInfo() {
        System.out.println("Capacity: " + capacity + " tons");
        System.out.println("Number of axles: " + numAxles);
    }
}


