public class BinarySearchTree {

    // A Node with a price, left arrow, and right arrow
    static class Node {
        int price;
        Node left;
        Node right;

        Node(int p) {
            price = p;
        }
    }

    // Inserting price using while loop
    static Node insert(Node root, int newPrice) {
        Node newNode = new Node(newPrice);

        // If the tree is empty, the new node becomes the root
        if (root == null) {
            return newNode;
        }

        Node current = root;
        while (true) {
            if (newPrice < current.price) {
                // Go left
                if (current.left == null) {
                    current.left = newNode;
                    break;
                }
                current = current.left;
            } else {
                // Go right
                if (current.right == null) {
                    current.right = newNode;
                    break;
                }
                current = current.right;
            }
        }
        return root;
    }

    // Print from smallest to largest (Left -> Print -> Right)
    static void printInOrder(Node root) {
        if (root == null) {
            return;
        }
        printInOrder(root.left);
        System.out.print(root.price + " ");
        printInOrder(root.right);
    }

    // Search for a price using while loop
    static boolean search(Node root, int target) {
        Node current = root;

        while (current != null) {
            if (target == current.price) {
                return true; // Found it!
            } else if (target < current.price) {
                current = current.left; // Look left
            } else {
                current = current.right; // Look right
            }
        }
        return false; // Reached the end, not found
    }

    public static void main(String[] args) {
        Node root = null;

        // Inserting vehicle price
        root = insert(root, 30000); 
        root = insert(root, 20000); 
        root = insert(root, 40000); 
        root = insert(root, 16000); 
        root = insert(root, 25000); 
        root = insert(root, 35000); 
        root = insert(root, 48000); 
        root = insert(root, 22000); 
        root = insert(root, 28000); 
        root = insert(root, 44000); 

        // Display all prices in order
        System.out.println("Inorder Traversal:");
        printInOrder(root);
        System.out.println("\n");

        // Searching target
        if (search(root, 25000)) {
            System.out.println("$25,000: Found");
        } else {
            System.out.println("$25,000: Not Found");
        }

        // Search target
        if (search(root, 32000)) {
            System.out.println("$32,000: Found");
        } else {
            System.out.println("$32,000: Not Found");
        }
    }
}