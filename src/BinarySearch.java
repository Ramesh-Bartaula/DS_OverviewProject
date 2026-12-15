import java.util.Arrays;

public class BinarySearch {

    public static void main(String[] args) {
        run();
    }

    public static void run() {
        System.out.println("---- Running Binary Search ----\n");
        
        String[] vehicles = {"V001", "V002", "V003", "V004", "V005", "V006", "V007", "V008", "V009", "V010"};
        String target = "V001";

        System.out.println("--- Original List ---");
        System.out.println(Arrays.toString(vehicles) + "\n");

        Arrays.sort(vehicles);
        System.out.println("--- Sorted List ---");
        System.out.println(Arrays.toString(vehicles));
        System.out.println("Target: '" + target + "'\n");

        int index = binarySearch(vehicles, target);

        System.out.println("\n--- Final Result ---");
        if (index != -1) {
            System.out.println("'" + target + "' found at index " + index);
        } else {
            System.out.println("'" + target + "' not found in the dataset.");
        }
    }

    public static int binarySearch(String[] arr, String target) {
        int low = 0;
        int high = arr.length - 1;
        int step = 1;

        System.out.println("--- Search Steps ---");

        while (low <= high) {
            int mid = low + (high - low) / 2;
            int comparison = arr[mid].compareToIgnoreCase(target);

            System.out.println("Step " + step + ":");
            System.out.println("  Search Range -> low = " + low + " ('" + arr[low] + "'), high = " + high + " ('" + arr[high] + "')");
            System.out.println("  Middle Index -> mid = " + mid + " (Value: '" + arr[mid] + "')");
            System.out.println("  Comparing '" + arr[mid] + "' with target '" + target + "' (comparison = " + comparison + ")");

            if (comparison == 0) {
                System.out.println("  Decision     -> Match found at index " + mid + "!");
                return mid;
            } else if (comparison < 0) {
                System.out.println("  Decision     -> '" + arr[mid] + "' comes BEFORE '" + target + "'. Moving low to " + (mid + 1) + ".\n");
                low = mid + 1;
            } else {
                System.out.println("  Decision     -> '" + arr[mid] + "' comes AFTER '" + target + "'. Moving high to " + (mid - 1) + ".\n");
                high = mid - 1;
            }
            
            step++;
        }

        System.out.println("  Search Range exhausted (low = " + low + " > high = " + high + "). Target not found.");
        return -1;
    }
}