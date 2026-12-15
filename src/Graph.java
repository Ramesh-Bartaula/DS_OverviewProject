import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class Graph {
    // Adjacency list representation using LinkedHashMap to preserve insert order
    private final Map<String, List<String>> adjacencyList;

    public Graph() {
        adjacencyList = new LinkedHashMap<>();
    }

    // Add vehicle vertex to the graph
    public void addVertex(String vehicle) {
        adjacencyList.putIfAbsent(vehicle, new ArrayList<>());
    }

    // Add undirected edge between two vehicles
    public void addEdge(String vehicle1, String vehicle2) {
        adjacencyList.get(vehicle1).add(vehicle2);
        adjacencyList.get(vehicle2).add(vehicle1);
    }

    // Display the adjacency list
    public void printAdjacencyList() {
        System.out.println("=== A2 Motors Vehicle Graph (Adjacency List) ===");
        for (Map.Entry<String, List<String>> entry : adjacencyList.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
        System.out.println();
    }

    // Breadth-First Search (BFS) starting from a given vehicle
    public void bfs(String startVehicle) {
        Set<String> visited = new LinkedHashSet<>();
        Queue<String> queue = new LinkedList<>();

        visited.add(startVehicle);
        queue.offer(startVehicle);

        while (!queue.isEmpty()) {
            String current = queue.poll();

            for (String neighbor : adjacencyList.getOrDefault(current, Collections.emptyList())) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.offer(neighbor);
                }
            }
        }

        System.out.println("BFS Traversal starting from " + startVehicle + ":");
        System.out.println(String.join(" -> ", visited));
        System.out.println();
    }

    // Depth-First Search (DFS) starting from a given vehicle
    public void dfs(String startVehicle) {
        Set<String> visited = new LinkedHashSet<>();
        dfsHelper(startVehicle, visited);

        System.out.println("DFS Traversal starting from " + startVehicle + ":");
        System.out.println(String.join(" -> ", visited));
        System.out.println();
    }

    private void dfsHelper(String current, Set<String> visited) {
        visited.add(current);

        for (String neighbor : adjacencyList.getOrDefault(current, Collections.emptyList())) {
            if (!visited.contains(neighbor)) {
                dfsHelper(neighbor, visited);
            }
        }
    }

    public static void main(String[] args) {
        Graph graph = new Graph();

        // Add vertices (Vehicles)
        String[] vehicles = {"Civic", "Accord", "HR-V", "CR-V", "Pilot", "Camry"};
        for (String vehicle : vehicles) {
            graph.addVertex(vehicle);
        }

        // Add undirected edges (Connections)
        graph.addEdge("Civic", "Accord");
        graph.addEdge("Civic", "HR-V");
        graph.addEdge("Accord", "Pilot");
        graph.addEdge("HR-V", "CR-V");
        graph.addEdge("CR-V", "Pilot");
        graph.addEdge("Pilot", "Camry");

        // Display the adjacency list
        graph.printAdjacencyList();

        // Perform BFS and DFS starting from Civic
        graph.bfs("Civic");
        graph.dfs("Civic");
    }
}