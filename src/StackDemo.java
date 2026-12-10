import java.util.Stack;

public class StackDemo {
    public static void main(String[] args) {
        Stack<String> vehicleStack = new Stack<>();

        // Stack with the 5 vehicles
        vehicleStack.push("Civic");
        vehicleStack.push("Accord");
        vehicleStack.push("HR-V");
        vehicleStack.push("CR-V");
        vehicleStack.push("Pilot");

        // Display the original Stack
        System.out.println("Original Stack: " + vehicleStack);

        // Push a new vehicle
        vehicleStack.push("Odyssey");

        // Display the vehicle at the top using peek()
        System.out.println("Top vehicle (peek): " + vehicleStack.peek());

        // Pop one vehicle using pop()
        String poppedVehicle = vehicleStack.pop();
        System.out.println("Popped vehicle: " + poppedVehicle);

        // Push another vehicle using push()
        vehicleStack.push("Ridgeline");

        // Display the final Stack
        System.out.println("Final Stack: " + vehicleStack);
    }
}