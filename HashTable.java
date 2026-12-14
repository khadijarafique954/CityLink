package project;


import java.util.LinkedList;

public class HashTable {

    private static final int SIZE = 31;

    private LinkedList<Location>[] table;
    private int collisions = 0;
    private int entries = 0;

    @SuppressWarnings("unchecked")
    public HashTable() {
        table = new LinkedList[SIZE];

        for (int i = 0; i < SIZE; i++) {
            table[i] = new LinkedList<>();
        }
    }

    private int hash(String key) {
        int hash = 0;

        for (int i = 0; i < key.length(); i++) {
            hash = (hash * 31 + key.charAt(i)) % SIZE;
        }

        return Math.abs(hash);
    }

    public void insert(Location location) {
        int index = hash(location.name);

        for (Location l : table[index]) {
            if (l.name.equalsIgnoreCase(location.name)) {
                System.out.println("Location already exists!");
                return;
            }
        }

        if (!table[index].isEmpty()) {
            collisions++;
        }

        table[index].add(location);
        entries++;
    }

    public Location search(String name) {
        int index = hash(name);

        for (Location l : table[index]) {
            if (l.name.equalsIgnoreCase(name)) {
                return l;
            }
        }

        return null;
    }

    public void delete(String name) {
        int index = hash(name);

        for (Location l : table[index]) {
            if (l.name.equalsIgnoreCase(name)) {
                table[index].remove(l);
                entries--;
                System.out.println("Location deleted.");
                return;
            }
        }

        System.out.println("Location not found.");
    }

    public void display() {
        System.out.println("\n========== HASH TABLE ==========");

        for (int i = 0; i < SIZE; i++) {
            System.out.print("Bucket " + i + ": ");

            for (Location l : table[i]) {
                System.out.print(l.name + " -> ");
            }

            System.out.println("NULL");
        }

        System.out.println("Total Entries: " + entries);
        System.out.println("Collisions: " + collisions);
        System.out.println("Load Factor: " +
                (double) entries / SIZE);
    }
}
