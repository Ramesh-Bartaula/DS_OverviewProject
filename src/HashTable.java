import java.util.HashMap;
import java.util.Map;

public class HashTable {
    public static void main(String[] args) {
    
        Map<Integer, String> vehicles = new HashMap<>();

        // 1. Add at least 5 initial CST Motors vehicles
        vehicles.put(101, "Civic");
        vehicles.put(102, "Accord");
        vehicles.put(103, "HR-V");
        vehicles.put(104, "CR-V");
        vehicles.put(105, "Pilot");

        // 2. Display the original HashMap
        System.out.println(" CST Motors: Original Vehicle Inventory ");
        System.out.println(vehicles);
        System.out.println();

        // 3. Add a new vehicle using put()
        vehicles.put(106, "Odyssey");
        System.out.println("Added new vehicle (ID 106): ");
        System.out.println();

        // 4. Search for a vehicle using containsKey() and get()
        int searchId = 103;
        System.out.println("Searching for Vehicle ID " + searchId + "...");
        if (vehicles.containsKey(searchId)) {
            System.out.println("Match found --> ID: " + searchId + ", Name: " + vehicles.get(searchId));
        } else {
            System.out.println("Vehicle ID " + searchId + " not found in inventory.");
        }
        System.out.println();

        // 5. Update an existing vehicle using put()
        int updateId = 102;
        vehicles.put(updateId, "Accord Hybrid");
        System.out.println("Updated Vehicle ID " + updateId + " to: " + vehicles.get(updateId));
        System.out.println();

        // 6. Remove a vehicle using remove()
        int removeId = 104;
        String removedVehicle = vehicles.remove(removeId);
        System.out.println("Removed Vehicle ID " + removeId + " (" + removedVehicle + ") from inventory.");
        System.out.println();

        // 7. Display the final HashMap
        System.out.println("  CST Motors: Final Vehicle Inventory   ");
        System.out.println(vehicles);
    }
}