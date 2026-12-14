package project;


import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        CityManager city = new CityManager("data/city.txt");

        System.out.println("\n");
        System.out.println("==============================================");
        System.out.println("       CITYLINK - SMART CITY SYSTEM");
        System.out.println("==============================================");
        System.out.println("       City Road Network Management");
        System.out.println("==============================================");

        while (true) {

            System.out.println("\n============== MAIN MENU ==============");
            System.out.println("1. Location Directory (Hashing)");
            System.out.println("2. City Map (Graph)");
            System.out.println("3. Network Check (BFS & DFS)");
            System.out.println("4. Fibre Network Planner (Kruskal & Prim)");
            System.out.println("5. Emergency Dispatch (Dijkstra)");
            System.out.println("6. Fire Station Planner (Floyd-Warshall)");
            System.out.println("0. Exit");
            System.out.println("========================================");

            System.out.print("Enter your choice: ");

            int choice;

            try {
                choice = sc.nextInt();
                sc.nextLine();
            } catch (Exception e) {
                System.out.println("Please enter a valid number!");
                sc.nextLine();
                continue;
            }

            switch (choice) {

                case 1:
                    city.locationDirectory();
                    break;

                case 2:
                    city.cityMap();
                    break;

                case 3:
                    city.networkCheck();
                    break;

                case 4:
                    city.fibrePlanner();
                    break;

                case 5:
                    city.emergencyDispatch();
                    break;

                case 6:
                    city.fireStationPlanner();
                    break;

                case 0:
                    System.out.println("\nThank you for using CityLink!");
                    System.out.println("Program terminated.");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
