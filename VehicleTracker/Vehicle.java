package VehicleTracker;

public class Vehicle {
    //Data fields for each vehicle
    private String name;
    private String plate;
    private String driver;
    private int speed;
    private double fuelLevel;

    //Constructor called for new vehicle creation
    public Vehicle(String name, String plate, String driver, int speed, double fuelLevel) {
        this.name = name;
        this.plate = plate;
        this.driver = driver;
        this.speed = speed;
        this.fuelLevel = fuelLevel;
    }

    //Getters to read the values entered
    public String getName(){
        return name;
    }
    public String getPlate(){
        return plate;
    }
    public String getDriver(){
        return driver;
    }
    public int getSpeed() {
        return speed;
    }
    public double getFuelLevel() {
        return fuelLevel;
    }

    //Setters to update the values
    public void setSpeed(int speed) {
        this.speed = speed;
    }
    public void setFuelLevel(double fuelLevel) {
        this.fuelLevel = fuelLevel;
    }

    //toString function for vehicle printing
    public String toString() {
        return "[ " + plate + " ] " + name + " | Driver: " + driver + " | Speed: " + speed + " km/h" + " | Fuel: " + fuelLevel + "%";
    }

}
