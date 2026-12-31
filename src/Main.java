public class Main {
    public static void main(String[] args) {

        Car car = new Car("BMW", 2025,4,"Petrol");

        Motorcycle motorcycle = new Motorcycle("Yamaha", 2023,true);

        Truck truck = new Truck("Volvo", 2024, 15.5, 3);

        Driver driver = new Driver("Rezzze", "221122");

        car.setDriver(driver);
        motorcycle.setDriver(driver);
        truck.setDriver(driver);

        Vehicle[] vehicles = {
                car,
                motorcycle,
                truck
        };

        driver.displayDriverInfo();
        for (int i = 0; i < vehicles.length; i++) {

            vehicles[i].startEngine();

            vehicles[i].displayInfo();

            vehicles[i].stopEngine();

            vehicles[i].displayDriverInfo();

            vehicles[i].printSeparator();
        }
    }
}