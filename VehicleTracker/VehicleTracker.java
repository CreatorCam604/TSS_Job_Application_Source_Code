package VehicleTracker;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class VehicleTracker {
    static ArrayList<Vehicle> fleet = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);
    static final String FILE_NAME = "fleet.txt";

    public static void main(String[] args) {
        System.out.println("Vehicle Tracker Started.");
        loadFleet();
        runMenu();
        saveFleet();
    }

    // Menu loop implementation
    public static void runMenu() {
        boolean running = true;

        while (running) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Add New Vehicle");
            System.out.println("2. View Fleet");
            System.out.println("3. Update Vehicle");
            System.out.println("4. Remove Vehicle");
            System.out.println("5. Exit");
            System.out.println("Choose: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1": addVehicle(); break;
                case "2": viewFleet(); break;
                case "3": updateVehicle(); break;
                case "4": removeVehicle(); break;
                case "5": running = false;
                System.out.println("Goodbye."); break;
                default: System.out.println("Invalid choice. Enter 1, 2 or 3."); break;

            }
        }
    }

    //Writes each vehicle entered to fleet.txt
    public static void saveFleet() {
        try {
            FileWriter writer = new FileWriter(FILE_NAME);
            for (Vehicle v : fleet) {
                writer.write(v.getName() + ", " + v.getPlate() + ", " + v.getDriver() + ", " + v.getSpeed() + ", " + v.getFuelLevel() + "\n");

            }
            writer.close();
            System.out.println("Fleet Saved.");
        } catch (IOException e) {
            System.out.println("Error saving fleet: " + e.getMessage());
        }
    }

    //Reads fleet.txt to build the ArrayList on start
    public static void loadFleet() {
        try {
            BufferedReader reader = new BufferedReader((new FileReader(FILE_NAME)));
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(", ");
                if (parts.length == 5) {
                    String name = parts[0];
                    String plate = parts[1];
                    String driver = parts[2];
                    int speed = Integer.parseInt(parts[3]);
                    double fuel = Double.parseDouble(parts[4]);
                    fleet.add(new Vehicle(name, plate, driver, speed, fuel));
                }
            }
            reader.close();
            System.out.println("Fleet loaded: " + fleet.size() + " vehicle(s).");
        } catch (IOException e) {
            System.out.println("No saved fleet found. Starting fresh.");
        }
    }

    //Add new vehicle method
    public static void addVehicle() {
        System.out.print("Vehicle Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Plate Number: ");
        String plate = scanner.nextLine().trim().toUpperCase();

        System.out.print("Driver Name: ");
        String driver = scanner.nextLine().trim();

        System.out.print("Current Speed (km/h): ");
        int speed = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Fuel Level (%): ");
        double fuel = Double.parseDouble(scanner.nextLine().trim());

        fleet.add(new Vehicle(name, plate, driver, speed, fuel));
        System.out.println("Vehicle Added: " + name);
    }

    //View current fleet
    public static void viewFleet() {
        if(fleet.isEmpty()){
            System.out.println("No vehicles in fleet.");
            return;
        }
        System.out.println("\n---FLEET---");
        for (int i = 0; i < fleet.size(); i++) {
            System.out.println((i + 1) + ". " + fleet.get(i));
        }
    }

    //Update Vehicle speed and fuel level
    public static void updateVehicle() {
        viewFleet();
        if (fleet.isEmpty()) {
            System.out.println("No vehicles to update, your fleet is empty.");
            return;
        }
        System.out.print("Enter vehicle number to update: ");
        int index = Integer.parseInt(scanner.nextLine().trim()) - 1;

        if (index < 0 || index >= fleet.size()) {
            System.out.println("Invalid Number.");
            return;
        }

        Vehicle v = fleet.get(index);
        System.out.println("Updating: " + v.getName());

        System.out.print("New Speed (km/h): ");
        int speed = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("New Fuel Level (%): ");
        double fuel = Double.parseDouble(scanner.nextLine().trim());

        v.setSpeed(speed);
        v.setFuelLevel(fuel);
        System.out.print("Updated: " + v);
    }

    //Delete vehicle from fleet
    public static void removeVehicle() {
        viewFleet();
        if (fleet.isEmpty()) {
            System.out.println("No vehicles to delete, your fleet is empty.");
            return;
        }

        System.out.print("Enter vehicle number to remove: ");
        int index = Integer.parseInt(scanner.nextLine().trim()) - 1;

        if (index < 0 || index >= fleet.size()) {
            System.out.println("Invalid number.");
            return;
        }

        Vehicle removed = fleet.remove(index);
        System.out.println("Removed: " + removed.getName());
    }
}
