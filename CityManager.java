package project;

import java.util.*;
import java.io.*;

public class CityManager {

    ArrayList<Location> locations = new ArrayList<>();
    double[][] matrix;
    HashTable hashTable = new HashTable();

    final double INF = Double.POSITIVE_INFINITY;

    Scanner sc = new Scanner(System.in);

    public CityManager(String file) {
        loadCity(file);
    }

    // LOAD CITY FILE
    private void loadCity(String file) {
        try {
            Scanner input = new Scanner(new File(file));

            int n = input.nextInt();
            int m = input.nextInt();
            input.nextLine();

            matrix = new double[n][n];

            for (int i = 0; i < n; i++) {
                Arrays.fill(matrix[i], INF);
                matrix[i][i] = 0;
            }

            for (int i = 0; i < n; i++) {
                String name = input.next();
                char type = input.next().charAt(0);

                Location location = new Location(name, type, i);
                locations.add(location);
                hashTable.insert(location);
            }

            for (int i = 0; i < m; i++) {
                String from = input.next();
                String to = input.next();
                double distance = input.nextDouble();

                Location a = hashTable.search(from);
                Location b = hashTable.search(to);

                if (a != null && b != null && distance > 0) {
                    matrix[a.index][b.index] = distance;
                    matrix[b.index][a.index] = distance;
                }
            }

            input.close();
            System.out.println("City data loaded successfully!");

        } catch (Exception e) {
            System.out.println("Error loading city.txt: " + e.getMessage());
            System.out.println("Make sure data/city.txt exists.");
        }
    }

    private int getIndex(String name) {
        Location l = hashTable.search(name);
        return l == null ? -1 : l.index;
    }

    private String getName(int i) {
        return locations.get(i).name;
    }

    private void rebuildHash() {
        hashTable = new HashTable();

        for (int i = 0; i < locations.size(); i++) {
            locations.get(i).index = i;
            hashTable.insert(locations.get(i));
        }
    }

    private void resizeMatrix(int newSize) {
        double[][] newMatrix = new double[newSize][newSize];

        for (int i = 0; i < newSize; i++) {
            Arrays.fill(newMatrix[i], INF);
            newMatrix[i][i] = 0;
        }

        if (matrix != null) {
            for (int i = 0; i < matrix.length; i++) {
                for (int j = 0; j < matrix.length; j++) {
                    newMatrix[i][j] = matrix[i][j];
                }
            }
        }

        matrix = newMatrix;
    }

    // ADJACENCY LIST
    private void displayAdjacencyList() {
        System.out.println("\n===== ADJACENCY LIST =====");

        for (int i = 0; i < locations.size(); i++) {
            System.out.print(getName(i) + " -> ");

            for (int j = 0; j < locations.size(); j++) {
                if (matrix[i][j] != INF && i != j) {
                    System.out.print(getName(j) + "(" +
                            matrix[i][j] + " km) -> ");
                }
            }

            System.out.println("NULL");
        }
    }

    // MODULE 1
    public void locationDirectory() {

        while (true) {
            System.out.println("\n===== LOCATION DIRECTORY =====");
            System.out.println("1. Search Location");
            System.out.println("2. Add Location");
            System.out.println("3. Delete Location");
            System.out.println("4. Display Hash Table");
            System.out.println("0. Back");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter location name: ");
                    String name = sc.nextLine();

                    Location l = hashTable.search(name);

                    if (l == null) {
                        System.out.println("Location not found!");
                    } else {
                        System.out.println("Name: " + l.name);
                        System.out.println("Type: " +
                                (l.type == 'H' ? "Hospital" : "Normal"));

                        System.out.println("Connected Roads:");

                        for (int j = 0; j < locations.size(); j++) {
                            if (matrix[l.index][j] != INF &&
                                    l.index != j) {
                                System.out.println(getName(j) + " - " +
                                        matrix[l.index][j] + " km");
                            }
                        }
                    }
                    break;

                case 2:
                    System.out.print("New location name: ");
                    String newName = sc.nextLine();

                    if (hashTable.search(newName) != null) {
                        System.out.println("Location already exists!");
                        break;
                    }

                    System.out.print("Type (H/N): ");
                    char type = Character.toUpperCase(sc.next().charAt(0));

                    if (type != 'H' && type != 'N') {
                        System.out.println("Invalid type!");
                        break;
                    }

                    locations.add(new Location(
                            newName, type, locations.size()));

                    resizeMatrix(locations.size());
                    rebuildHash();

                    System.out.println("Location added successfully!");
                    break;

                case 3:
                    System.out.print("Enter location to delete: ");
                    String deleteName = sc.nextLine();

                    int index = getIndex(deleteName);

                    if (index == -1) {
                        System.out.println("Location not found!");
                        break;
                    }

                    locations.remove(index);

                    double[][] newMatrix =
                            new double[locations.size()][locations.size()];

                    for (int i = 0; i < locations.size(); i++) {
                        for (int j = 0; j < locations.size(); j++) {
                            int oldI = i < index ? i : i + 1;
                            int oldJ = j < index ? j : j + 1;

                            newMatrix[i][j] = matrix[oldI][oldJ];
                        }
                    }

                    matrix = newMatrix;
                    rebuildHash();

                    System.out.println("Location deleted successfully!");
                    break;

                case 4:
                    hashTable.display();
                    break;

                case 0:
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // MODULE 2
    public void cityMap() {

        while (true) {
            System.out.println("\n===== CITY MAP =====");
            System.out.println("1. Display Adjacency List");
            System.out.println("2. Display Adjacency Matrix");
            System.out.println("3. Add Road");
            System.out.println("4. Remove Road");
            System.out.println("5. City Statistics");
            System.out.println("0. Back");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    displayAdjacencyList();
                    break;

                case 2:
                    System.out.print("       ");

                    for (Location l : locations)
                        System.out.printf("%12s", l.name);

                    System.out.println();

                    for (int i = 0; i < locations.size(); i++) {
                        System.out.printf("%-12s", getName(i));

                        for (int j = 0; j < locations.size(); j++) {
                            String value = matrix[i][j] == INF
                                    ? "INF"
                                    : String.format("%.1f", matrix[i][j]);

                            System.out.printf("%12s", value);
                        }

                        System.out.println();
                    }
                    break;

                case 3:
                    System.out.print("From: ");
                    String from = sc.nextLine();

                    System.out.print("To: ");
                    String to = sc.nextLine();

                    System.out.print("Distance: ");
                    double distance = sc.nextDouble();
                    sc.nextLine();

                    int a = getIndex(from);
                    int b = getIndex(to);

                    if (a == -1 || b == -1 || a == b ||
                            distance <= 0 || !Double.isFinite(distance)) {
                        System.out.println("Invalid road information!");
                    } else {
                        matrix[a][b] = distance;
                        matrix[b][a] = distance;
                        System.out.println("Road added successfully!");
                    }
                    break;

                case 4:
                    System.out.print("From: ");
                    from = sc.nextLine();

                    System.out.print("To: ");
                    to = sc.nextLine();

                    a = getIndex(from);
                    b = getIndex(to);

                    if (a == -1 || b == -1 ||
                            matrix[a][b] == INF) {
                        System.out.println("Road does not exist!");
                    } else {
                        matrix[a][b] = INF;
                        matrix[b][a] = INF;
                        System.out.println("Road removed!");
                    }
                    break;

                case 5:
                    int busiest = -1;
                    int max = -1;
                    int roads = 0;

                    for (int i = 0; i < locations.size(); i++) {
                        int degree = 0;

                        for (int j = 0; j < locations.size(); j++) {
                            if (i != j && matrix[i][j] != INF)
                                degree++;
                        }

                        roads += degree;

                        if (degree > max) {
                            max = degree;
                            busiest = i;
                        }
                    }

                    System.out.println("Locations: " + locations.size());
                    System.out.println("Roads: " + roads / 2);

                    if (busiest != -1)
                        System.out.println("Busiest Junction: " +
                                getName(busiest) + " (" + max + " roads)");
                    break;

                case 0:
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // BFS
    private void bfs(int start) {
        boolean[] visited = new boolean[locations.size()];
        Queue<Integer> queue = new LinkedList<>();

        visited[start] = true;
        queue.add(start);

        System.out.print("BFS Order: ");

        while (!queue.isEmpty()) {
            int u = queue.poll();
            System.out.print(getName(u) + " -> ");

            for (int v = 0; v < locations.size(); v++) {
                if (matrix[u][v] != INF &&
                        u != v && !visited[v]) {
                    visited[v] = true;
                    queue.add(v);
                }
            }
        }

        System.out.println("END");
    }

    // DFS
    private void dfsVisit(int u, boolean[] visited) {
        visited[u] = true;
        System.out.print(getName(u) + " -> ");

        for (int v = 0; v < locations.size(); v++) {
            if (matrix[u][v] != INF &&
                    u != v && !visited[v]) {
                dfsVisit(v, visited);
            }
        }
    }

    // MODULE 3
    public void networkCheck() {

        System.out.println("\n===== NETWORK CHECK =====");

        System.out.print("Enter starting location: ");
        String name = sc.nextLine();

        int start = getIndex(name);

        if (start == -1) {
            System.out.println("Location not found!");
            return;
        }

        bfs(start);

        boolean[] visited = new boolean[locations.size()];

        System.out.print("DFS Order: ");
        dfsVisit(start, visited);
        System.out.println("END");

        Arrays.fill(visited, false);

        int components = 0;

        System.out.println("\n===== SEPARATE AREAS =====");

        for (int i = 0; i < locations.size(); i++) {
            if (!visited[i]) {
                components++;
                System.out.print("Area " + components + ": ");

                componentDFS(i, visited);

                System.out.println();
            }
        }

        if (components == 1)
            System.out.println("City is CONNECTED.");
        else
            System.out.println("City is NOT CONNECTED. Areas: " +
                    components);

        System.out.print("\nFrom location: ");
        String from = sc.nextLine();

        System.out.print("To location: ");
        String to = sc.nextLine();

        int a = getIndex(from);
        int b = getIndex(to);

        if (a == -1 || b == -1) {
            System.out.println("Invalid location!");
            return;
        }

        fewestRoads(a, b);
    }

    private void componentDFS(int u, boolean[] visited) {
        visited[u] = true;
        System.out.print(getName(u) + " ");

        for (int v = 0; v < locations.size(); v++) {
            if (matrix[u][v] != INF &&
                    u != v && !visited[v]) {
                componentDFS(v, visited);
            }
        }
    }

    private void fewestRoads(int start, int end) {
        int n = locations.size();

        int[] parent = new int[n];
        Arrays.fill(parent, -1);

        boolean[] visited = new boolean[n];
        Queue<Integer> queue = new LinkedList<>();

        visited[start] = true;
        queue.add(start);

        while (!queue.isEmpty()) {
            int u = queue.poll();

            if (u == end)
                break;

            for (int v = 0; v < n; v++) {
                if (u != v && matrix[u][v] != INF &&
                        !visited[v]) {
                    visited[v] = true;
                    parent[v] = u;
                    queue.add(v);
                }
            }
        }

        if (!visited[end]) {
            System.out.println("No route exists!");
            return;
        }

        ArrayList<Integer> path = new ArrayList<>();

        for (int v = end; v != -1; v = parent[v])
            path.add(v);

        Collections.reverse(path);

        System.out.println("Fewest Roads: " + (path.size() - 1));

        for (int v : path)
            System.out.print(getName(v) + " -> ");

        System.out.println("END");
    }

    // GET ALL ROADS
    private ArrayList<Road> getRoads() {
        ArrayList<Road> roads = new ArrayList<>();

        for (int i = 0; i < locations.size(); i++) {
            for (int j = i + 1; j < locations.size(); j++) {
                if (matrix[i][j] != INF) {
                    roads.add(new Road(i, j, matrix[i][j]));
                }
            }
        }

        return roads;
    }

    // MODULE 4: KRUSKAL
    private void kruskal() {
        ArrayList<Road> roads = getRoads();

        roads.sort(Comparator.comparingDouble(r -> r.distance));

        DisjointSet ds = new DisjointSet(locations.size());

        double total = 0;
        int selected = 0;

        System.out.println("\n===== KRUSKAL ALGORITHM =====");

        for (Road r : roads) {
            if (ds.union(r.from, r.to)) {
                System.out.println("ACCEPTED: " +
                        getName(r.from) + " - " +
                        getName(r.to) + " : " +
                        r.distance + " km");

                total += r.distance;
                selected++;
            } else {
                System.out.println("REJECTED: " +
                        getName(r.from) + " - " +
                        getName(r.to) +
                        " (Cycle would be created)");
            }
        }

        System.out.println("Selected Roads: " + selected);

        if (selected != locations.size() - 1)
            System.out.println("Network disconnected: spanning tree impossible.");
        else
            System.out.printf("Total Cable Length: %.2f km%n", total);
    }

    // MODULE 4: PRIM
    private void prim(int start) {

        int n = locations.size();

        boolean[] visited = new boolean[n];
        MinHeap heap = new MinHeap();

        double total = 0;
        int selected = 0;

        visited[start] = true;

        for (int j = 0; j < n; j++) {
            if (matrix[start][j] != INF && start != j) {
                heap.insert(new Road(start, j, matrix[start][j]));
            }
        }

        System.out.println("\n===== PRIM ALGORITHM =====");

        while (!heap.isEmpty() && selected < n - 1) {

            Road r = heap.extractMin();

            if (visited[r.to])
                continue;

            visited[r.to] = true;
            selected++;
            total += r.distance;

            System.out.println(getName(r.from) + " - " +
                    getName(r.to) + " : " +
                    r.distance + " km");

            for (int j = 0; j < n; j++) {
                if (matrix[r.to][j] != INF &&
                        r.to != j && !visited[j]) {
                    heap.insert(new Road(
                            r.to, j, matrix[r.to][j]));
                }
            }
        }

        System.out.println("Selected Roads: " + selected);

        if (selected != n - 1)
            System.out.println("Network disconnected: spanning tree impossible.");
        else
            System.out.printf("Total Cable Length: %.2f km%n", total);
    }

    public void fibrePlanner() {

        System.out.println("\n===== FIBRE NETWORK PLANNER =====");

        kruskal();

        System.out.print("\nEnter central office location for Prim: ");
        String name = sc.nextLine();

        int start = getIndex(name);

        if (start == -1) {
            System.out.println("Location not found!");
            return;
        }

        prim(start);
    }

    // DIJKSTRA
    private double[] dijkstra(int start, int[] parent) {

        int n = locations.size();

        double[] dist = new double[n];
        boolean[] visited = new boolean[n];

        Arrays.fill(dist, INF);
        Arrays.fill(parent, -1);

        dist[start] = 0;

        for (int count = 0; count < n; count++) {

            int u = -1;

            for (int i = 0; i < n; i++) {
                if (!visited[i] &&
                        (u == -1 || dist[i] < dist[u])) {
                    u = i;
                }
            }

            if (u == -1 || dist[u] == INF)
                break;

            visited[u] = true;

            for (int v = 0; v < n; v++) {

                if (matrix[u][v] != INF &&
                        u != v && !visited[v]) {

                    double newDist = dist[u] + matrix[u][v];

                    if (newDist < dist[v]) {
                        dist[v] = newDist;
                        parent[v] = u;
                    }
                }
            }
        }

        return dist;
    }

    private void printRoute(int start, int end,
                            double distance, int[] parent) {

        if (distance == INF) {
            System.out.println("No reachable route exists!");
            return;
        }

        ArrayList<Integer> path = new ArrayList<>();

        for (int v = end; v != -1; v = parent[v])
            path.add(v);

        Collections.reverse(path);

        for (int i = 0; i < path.size(); i++) {
            System.out.print(getName(path.get(i)));

            if (i != path.size() - 1)
                System.out.print(" -> ");
        }

        System.out.printf(" : %.2f km%n", distance);
    }

    // MODULE 5
    public void emergencyDispatch() {

        System.out.println("\n===== EMERGENCY DISPATCH =====");

        System.out.print("Enter emergency location: ");
        String name = sc.nextLine();

        int destination = getIndex(name);

        if (destination == -1) {
            System.out.println("Location not found!");
            return;
        }

        int[] parent = new int[locations.size()];

        double[] dist = dijkstra(destination, parent);

        int hospital = -1;
        double shortest = INF;

        for (int i = 0; i < locations.size(); i++) {

            if (locations.get(i).type == 'H' &&
                    dist[i] < shortest) {

                shortest = dist[i];
                hospital = i;
            }
        }

        if (hospital == -1 || shortest == INF) {
            System.out.println("No hospital can reach this location!");
            return;
        }

        System.out.println("Nearest Hospital: " + getName(hospital));
        System.out.print("Ambulance Route: ");

        int[] hospitalParent = new int[locations.size()];
        double[] hospitalDist = dijkstra(hospital, hospitalParent);

        printRoute(hospital, destination,
                hospitalDist[destination], hospitalParent);

        System.out.print("\nDo you want to close a road? (Y/N): ");
        char choice = Character.toUpperCase(sc.next().charAt(0));
        sc.nextLine();

        if (choice == 'Y') {

            System.out.print("Road starting location: ");
            String from = sc.nextLine();

            System.out.print("Road ending location: ");
            String to = sc.nextLine();

            int a = getIndex(from);
            int b = getIndex(to);

            if (a == -1 || b == -1 || matrix[a][b] == INF) {
                System.out.println("Invalid road!");
                return;
            }

            double oldDistance = hospitalDist[destination];
            double saved = matrix[a][b];

            matrix[a][b] = INF;
            matrix[b][a] = INF;

            int[] newParent = new int[locations.size()];
            double[] newDist = dijkstra(hospital, newParent);

            System.out.println("\nNew Ambulance Route:");

            printRoute(hospital, destination,
                    newDist[destination], newParent);

            if (newDist[destination] == INF) {
                System.out.println("Road closure disconnected the destination.");
            } else if (oldDistance != INF) {
                System.out.printf("Additional Distance: %.2f km%n",
                        newDist[destination] - oldDistance);
            }

            System.out.print("\nReopen closed road? (Y/N): ");
            char reopen = Character.toUpperCase(
                    sc.next().charAt(0));
            sc.nextLine();

            if (reopen == 'Y') {
                matrix[a][b] = saved;
                matrix[b][a] = saved;
                System.out.println("Road restored.");
            }
        }
    }

    // MODULE 6: FLOYD WARSHALL
    public void fireStationPlanner() {

        System.out.println("\n===== FIRE STATION PLANNER =====");

        int n = locations.size();

        double[][] dist = new double[n][n];
        int[][] next = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                dist[i][j] = matrix[i][j];

                if (i == j)
                    next[i][j] = i;
                else if (matrix[i][j] != INF)
                    next[i][j] = j;
                else
                    next[i][j] = -1;
            }
        }

        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {

                    if (dist[i][k] != INF &&
                            dist[k][j] != INF &&
                            dist[i][k] + dist[k][j] < dist[i][j]) {

                        dist[i][j] = dist[i][k] + dist[k][j];
                        next[i][j] = next[i][k];
                    }
                }
            }
        }

        // DISTANCE TABLE
        System.out.println("\n===== ALL PAIRS SHORTEST DISTANCES =====");

        System.out.printf("%-15s", "Location");

        for (Location l : locations)
            System.out.printf("%12s", l.name);

        System.out.println();

        for (int i = 0; i < n; i++) {

            System.out.printf("%-15s", getName(i));

            for (int j = 0; j < n; j++) {

                if (dist[i][j] == INF)
                    System.out.printf("%12s", "INF");
                else
                    System.out.printf("%12.1f", dist[i][j]);
            }

            System.out.println();
        }

        // SHORTEST PATH
        System.out.print("\nEnter source location: ");
        String from = sc.nextLine();

        System.out.print("Enter destination location: ");
        String to = sc.nextLine();

        int a = getIndex(from);
        int b = getIndex(to);

        if (a == -1 || b == -1) {
            System.out.println("Invalid location!");
        } else if (next[a][b] == -1) {
            System.out.println("No route exists!");
        } else {

            System.out.print("Shortest Path: ");

            int current = a;

            System.out.print(getName(current));

            while (current != b) {
                current = next[current][b];
                System.out.print(" -> " + getName(current));
            }

            System.out.printf(" : %.2f km%n", dist[a][b]);
        }

        // BEST FIRE STATION LOCATION
        double bestDistance = INF;
        int bestLocation = -1;

        for (int i = 0; i < n; i++) {

            double farthest = 0;
            boolean reachable = true;

            for (int j = 0; j < n; j++) {

                if (dist[i][j] == INF) {
                    reachable = false;
                    break;
                }

                farthest = Math.max(farthest, dist[i][j]);
            }

            if (reachable && farthest < bestDistance) {
                bestDistance = farthest;
                bestLocation = i;
            }
        }

        System.out.println("\n===== FIRE STATION RECOMMENDATION =====");

        if (bestLocation == -1) {
            System.out.println("No single location can reach the entire city.");
        } else {
            System.out.println("Recommended Location: " +
                    getName(bestLocation));

            System.out.printf("Farthest Distance: %.2f km%n",
                    bestDistance);
        }
    }
}
