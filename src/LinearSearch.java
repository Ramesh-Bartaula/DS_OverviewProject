import java.util.Arrays;

public class LinearSearch{
    public static void run() {

        System.out.println("----Running Linear Search---- ");
        System.out.println(" ");
        String[] vehicles = {"Accord", "Accord", "Civic", "Civic", "CR-V", "HR-V", "Odyssey", "Passport", "Pilot", "Ridgeline"};
        String target = "pilot";

        System.out.println("--- Original List ---");
        System.out.println(Arrays.toString(vehicles));

        int counter = 0;

        for (int i = 0; i < vehicles.length; i++) {
            if (vehicles[i].equalsIgnoreCase(target)) {
                System.out.println(target + " found in position:" + i);
                counter++;
            }
        }

        if (counter == 0) {
            System.out.println(target + " not found ");
        }

        else{

        System.out.println(target + " found and Total number of " + target + " = " + counter);

        }
    }
}
