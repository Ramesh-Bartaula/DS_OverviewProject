import java.util.Arrays;

public class LinearSearch {

    public static void main(String[] args) {
        run();
    }

    public static void run() {
        System.out.println("---- Running Linear Search ----\n");

        String[] vehicles = {"Accord", "Accord", "Civic", "Civic", "CR-V", "HR-V", "Odyssey", "Passport", "Pilot", "Ridgeline"};
        String target = "pilot";

        System.out.println("--- Original List ---");
        System.out.println(Arrays.toString(vehicles));
        System.out.println("Target: '" + target + "' (case-insensitive)\n");

        int counter = 0;

        System.out.println("--- Search Steps ---");

        for (int i = 0; i < vehicles.length; i++) {
            boolean isMatch = vehicles[i].equalsIgnoreCase(target);

            System.out.println("Step " + (i + 1) + " (Index " + i + "):");
            System.out.println("  Checking value -> '" + vehicles[i] + "' against target '" + target + "'");

            if (isMatch) {
                counter++;
                System.out.println("  Decision       -> MATCH! Found at index " + i + ". Total matches so far: " + counter + "\n");
            } else {
                System.out.println("  Decision       -> No match. Moving to next index.\n");
            }
        }

        System.out.println("--- Final Result ---");
        if (counter == 0) {
            System.out.println("'" + target + "' not found in the list.");
        } else {
            System.out.println("'" + target + "' found! Total occurrences = " + counter);
        }
    }
}