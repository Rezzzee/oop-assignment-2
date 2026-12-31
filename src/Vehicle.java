public abstract class Vehicle {

    private String brand;
    protected int year;
    private Driver driver;
    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }
    public void setDriver(Driver driver) {
        this.driver = driver;
    }
    public abstract void startEngine();

    public abstract void stopEngine();
    public void displayInfo(){
        System.out.println("Brand: "+brand);
        System.out.println("Year: "+year);
    }
    public void displayDriverInfo() {
        if (driver == null) {
            System.out.println("No driver assigned.");
            return;
        }

        driver.displayDriverInfo();
    }
    void printSeparator() {
        System.out.println("-------------------");
    }
    //Dear teacher this is default access
}