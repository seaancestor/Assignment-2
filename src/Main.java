
public class Main {

    public static void main(String[] args) {

        Car car = new Car("Camry", 2022, 4, "Petrol");

        Motorcycle motorcycle =
                new Motorcycle("Mers", 2023, false);

        Truck truck =
                new Truck("Man", 2021, 12.5, 6);

        Driver driver1 =
                new Driver("Yermur", "KZ123456");

        Driver driver2 =
                new Driver("Donik", "KZ789012");

        car.setDriver(driver1);

        motorcycle.setDriver(driver2);

        truck.setDriver(driver1);

        Vehicle[] vehicles = {
                car,
                motorcycle,
                truck
        };

        for (Vehicle vehicle : vehicles) {

            System.out.println("\n==============");


            vehicle.startEngine();


            vehicle.displayInfo();


            if (vehicle instanceof Car) {
                ((Car) vehicle).displayCarInfo();

            } else if (vehicle instanceof Motorcycle) {
                ((Motorcycle) vehicle).displayMotorcycleInfo();

            } else if (vehicle instanceof Truck) {
                ((Truck) vehicle).displayTruckInfo();
            }

            vehicle.displayDriverInfo();

            vehicle.stopEngine();
        }

        System.out.println("\nAll vehicles.");
    }
}


