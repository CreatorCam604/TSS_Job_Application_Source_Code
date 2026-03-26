import javax.xml.namespace.QName;
import java.util.ArrayList;
import java.util.Scanner;

public class FleetManager {
    public static void main(String[] args) {
        ArrayList<String> fleet = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        for (int i = 0; i < 3; i++) {
            System.out.print("Enter Vehicle Name: ");
            String name = scanner.nextLine();
            fleet.add(name.trim().toUpperCase());
        }

        System.out.println("---YOUR FLEET---");

        for (int i = 0; i < fleet.size(); i++) {
            System.out.println((i + 1) + ". " + fleet.get(i));
        }

        System.out.print("Choose a vehicle to delete: ");
        String removeTarget = scanner.nextLine().trim();
        for (int i = 0; i < fleet.size(); i++) {
            if (fleet.get(i).equalsIgnoreCase(removeTarget)) {
                fleet.remove(i);
                break;
            }
        }

        System.out.println("---UPDATED FLEET---");

        for (int i = 0; i < fleet.size(); i++) {
            String vehicle = fleet.get(i);
            System.out.println((i + 1) + ". " + vehicle + " (" + vehicle.length() + " chars)");
        }

        System.out.print("Search Fleet: ");
        String searchTerm = scanner.nextLine().trim().toUpperCase();

        System.out.println("---SEARCH RESULTS---");
        for (String vehicle : fleet) {
            if(vehicle.contains(searchTerm)) {
                System.out.println(vehicle);
            }
        }
    }
}
