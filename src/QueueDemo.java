import java.util.LinkedList;
import java.util.Queue;

public class QueueDemo {
    public static void main(String[] args) {
      
        Queue<String> vehicles = new LinkedList<>();
        vehicles.offer("Civic");
        vehicles.offer("Accord");
        vehicles.offer("HR-V");
        vehicles.offer("CR-V");
        vehicles.offer("Pilot");

        
        System.out.println("Original Queue: " + vehicles);

       
        vehicles.offer("Passport");
        System.out.println("After adding 'Passport': " + vehicles);

       
        String removedVehicle = vehicles.poll();
        System.out.println("Removed vehicle: " + removedVehicle);

       
        String nextVehicle = vehicles.peek();
        System.out.println("Next vehicle in line: " + nextVehicle);

       
        System.out.println("Current Queue Size: " + vehicles.size());

       
        System.out.println("Is the queue empty? " + vehicles.isEmpty());

       
        System.out.println("Final Queue: " + vehicles);
    }
}