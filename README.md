# 🌆 CityLink – Smart City Road Network Management System

**A Java-Based Data Structures and Algorithms Project**

## 📌 About the Project

CityLink is a console-based Java application developed to manage and analyze a city's road network using Data Structures and Algorithms.

The city is represented as a weighted, undirected graph where locations such as hospitals, markets, universities, sectors, and transport stations are vertices, while roads are weighted edges representing distances in kilometers.

The system helps manage city locations, analyze road connectivity, plan minimum-cost fibre networks, find shortest ambulance routes, and recommend the best location for a new fire station.

## 🎯 Project Objectives

- Efficiently store and search city locations using Hashing.
- Represent the city road network using Graphs.
- Analyze network connectivity using BFS and DFS.
- Calculate minimum spanning trees using Kruskal and Prim.
- Find shortest emergency routes using Dijkstra.
- Recommend an optimal fire station location using Floyd-Warshall.

## 🛠️ Technologies Used

- **Programming Language:** Java
- **IDE:** Eclipse
- **Data Structures:** Hash Table, Linked List, ArrayList, Queue, Adjacency Matrix
- **Algorithms:** BFS, DFS, Kruskal, Prim, Dijkstra, Floyd-Warshall
- **File Handling:** Text File (city.txt)

## 🚀 Features and Modules

### 1. Location Directory – Hashing
- Search locations by name.
- Add and delete locations.
- Display location details and connected roads.
- Display Hash Table buckets.
- Show collisions and load factor.
- Collision handling using Separate Chaining.

### 2. City Map – Graph Representation
- Store the city using Adjacency List and Adjacency Matrix.
- Display both graph representations.
- Add and remove roads.
- Calculate total locations and roads.
- Identify the busiest junction.

### 3. Network Check – BFS and DFS
- Perform Breadth First Search (BFS).
- Perform Depth First Search (DFS).
- Display traversal order.
- Check whether the city is connected.
- Identify separate connected components.
- Find the minimum number of roads between two locations.

### 4. Fibre Network Planner – Kruskal and Prim
- Implement Kruskal's Minimum Spanning Tree algorithm.
- Implement Prim's Minimum Spanning Tree algorithm.
- Use a custom Disjoint Set (Union-Find).
- Use a custom Min-Heap.
- Display accepted and rejected roads.
- Calculate minimum total fibre cable length.

### 5. Emergency Dispatch – Dijkstra
- Find the nearest reachable hospital.
- Calculate the shortest ambulance route.
- Display the complete route and distance.
- Temporarily close a road.
- Calculate an alternative route and additional distance.
- Handle unreachable destinations.

### 6. Fire Station Planner – Floyd-Warshall
- Calculate shortest distances between all pairs of locations.
- Display the shortest-distance matrix.
- Show INF for unreachable locations.
- Find shortest paths between selected locations.
- Recommend the best fire station location using the minimum eccentricity criterion.

## 🏙️ City Network Information

The project includes:

- **Total Locations:** 15
- **Total Roads:** 25
- **Hospitals:** 3
- **Graph Type:** Weighted Undirected Graph

### Locations

1. City_Hospital
2. Sector_A
3. Sector_B
4. Sector_C
5. Sector_D
6. Main_Market
7. Central_Mall
8. University
9. Tech_Park
10. North_Hospital
11. South_Hospital
12. Bus_Terminal
13. Railway_Station
14. City_Center
15. Industrial_Area

## 📂 Project Structure

```text
CityLink/
│
├── src/
│   └── citylink/
│       ├── Main.java
│       ├── Location.java
│       ├── Road.java
│       ├── HashTable.java
│       ├── MinHeap.java
│       ├── DisjointSet.java
│       └── CityManager.java
│
├── data/
│   └── city.txt
│
├── screenshots/
│
└── README.md
```

## ▶️ How to Run

1. Install Java JDK on your computer.
2. Install Eclipse IDE.
3. Open Eclipse.
4. Import the CityLink Java project.
5. Ensure that the `data` folder contains `city.txt`.
6. Open `Main.java`.
7. Right-click and select **Run As → Java Application**.
8. The CityLink main menu will appear.
9. Select any module by entering its number.

## 📊 Algorithm Time Complexity

Let V represent the number of locations and E represent the number of roads.

| Algorithm | Time Complexity |
|---|---|
| Hash Table Search | Average O(1), Worst O(V) |
| BFS | O(V²) |
| DFS | O(V²) |
| Fewest Roads BFS | O(V²) |
| Kruskal | O(E log E) |
| Prim (Min-Heap) | O((V + E) log E) |
| Dijkstra | O(V²) |
| Floyd-Warshall | O(V³) |

*Note: BFS, DFS and Dijkstra use an adjacency matrix in this implementation.*

## 📸 Screenshots

Screenshots of the running application will be added here.

| Module | Screenshot |
|---|---|
| Main Menu | `screenshots/main-menu.png` |
| Location Directory | `screenshots/location-directory.png` |
| City Map | `screenshots/city-map.png` |
| Network Check | `screenshots/network-check.png` |
| Fibre Network Planner | `screenshots/fibre-network.png` |
| Emergency Dispatch | `screenshots/emergency-dispatch.png` |
| Fire Station Planner | `screenshots/fire-station.png` |
| City Graph | `screenshots/city-graph.png` |

## 🎓 Learning Outcomes

This project demonstrates the practical implementation of:

- Hashing and collision handling.
- Graph representation and traversal.
- Minimum Spanning Tree algorithms.
- Shortest Path algorithms.
- Custom Heap implementation.
- Disjoint Set Union-Find.
- File handling in Java.
- Object-Oriented Programming concepts.

## 📝 Conclusion

CityLink provides an efficient approach to city road network management through the practical implementation of fundamental Data Structures and Algorithms.

It demonstrates how graph-based algorithms can solve real-world problems such as location management, road connectivity, fibre network planning, emergency route optimization, and fire station placement.

---

**Project Name:** CityLink – Smart City Road Network Management System

**Project Type:** Data Structures and Algorithms

**Language:** Java

**IDE:** Eclipse

**Developed for:** Data Structures and Algorithms Course
