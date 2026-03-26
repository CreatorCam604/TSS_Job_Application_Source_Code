import javax.swing.plaf.synth.SynthTextAreaUI;

public class VehicleCheck {

    public static void main(String[] args) {

        //Calling the methods
        printVehicleInfo("Ford Figo", 110, 12.4, true);

        String status = getSpeedStatus("Mazda", 134);
        System.out.println(status);

        printCheckpoints(5);

    }

    public static void printVehicleInfo (String name, int speed, double fuel, boolean engine) {
        System.out.println(name);
        System.out.println(speed);
        System.out.println(fuel);
        System.out.println(engine);
    }

    public static String getSpeedStatus (String name, int speed) {
        if (speed > 120) {
            return "Vehicle: " + name + " is speeding. Driver speed: " + speed;
        } else if (speed > 0) {
            return "Vehicle: " + name + " is driving within the speed limit. Driver speed: " + speed;
        } else {
            return "Vehicle: " + name + " is stopped. Driver speed: " + speed;
        }
    }

    public static void printCheckpoints (int count) {
        for (int i = 1; i <= count; i++) {
            System.out.println("Checkpoint: " + i);
        }
    }
}
