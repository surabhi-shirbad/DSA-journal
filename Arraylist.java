
import java.util.ArrayList;
import java.util.Scanner;

public class Arraylist {
    public static void main(String[] args) {
        ArrayList<String> vehicleNames = new ArrayList<>();
        ArrayList<Integer> numTires = new ArrayList<>();
        ArrayList<Integer> engineCapacities = new ArrayList<>();

        // Adding vehicle data
        vehicleNames.add("Bike");
        numTires.add(2);
        engineCapacities.add(150);

        vehicleNames.add("Car");
        numTires.add(4);
        engineCapacities.add(1200);

        vehicleNames.add("Truck");
        numTires.add(6);
        engineCapacities.add(8000);

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the name of the vehicle you want details for: ");
        String inputName = sc.nextLine().toLowerCase();

        boolean found = false;
        for (int i = 0; i < vehicleNames.size(); i++) {
            if (vehicleNames.get(i).toLowerCase().equals(inputName)) {
                System.out.println("Vehicle Name: " + vehicleNames.get(i));
                System.out.println("Number of Tires: " + numTires.get(i));
                System.out.println("Engine Capacity: " + engineCapacities.get(i) + " CC");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Vehicle not found.");
        }

        sc.close();
    }
}