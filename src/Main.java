import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n==============================");
            System.out.println("            Options            ");
            System.out.println("==============================");
            System.out.println("1. Binary Search");
            System.out.println("2. Linear Search");
            System.out.println("3. Sorting Algorithms");
            System.out.println("4. Binary Search Tree");
            System.out.println("5. Queue");
            System.out.println("6. Stack");
            System.out.println("7. Hash Table");
            System.out.println("8. Graph");
            System.out.println("9. Exit");

            System.out.print("Choose an option (1-9): ");

            int choice;
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
            } else {
                System.out.println("Invalid input. Please enter a number between 1 and 4.");
                scanner.next(); // Clear invalid input
                continue;
            }

            switch (choice) {
                case 1:
                    BinarySearch.run();
                    break;
                case 2:
                    LinearSearch.run();
                    break;
                case 3:
                    Sorting.run(scanner);
                    break;
                case 4:
                    BinarySearchTree.main(new String[]{});
                    break;
                case 5:
                    QueueDemo.main(new String[]{});
                    break;
                case 6:
                    StackDemo.main(new String[]{});
                    break; 
                case 7:
                    HashTable.main(new String[]{});
                    break;  
                case 8:
                    Graph.main(new String[]{}); 
                case 9:
                    running = false;
                    System.out.println("Exiting program. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Please choose between 1 and 9.");
            }
        }
        scanner.close();
    }
}
