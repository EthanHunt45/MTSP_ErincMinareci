# Multiple Traveling Salesman Problem (mTSP) Solver

This project provides an object-oriented solution to the **Multiple Traveling Salesman Problem (mTSP)** using a two-phase approach: **Random Initialization** and **Heuristic Optimization**. The goal is to minimize the total travel distance for multiple salesmen departing from and returning to multiple depots across 81 cities in Turkey.

## 🚀 Features

- **Phase I:** Generates 100,000 random valid solutions and selects the best baseline.
- **Phase II:** Applies a Heuristic Algorithm for 5,000,000 iterations using local search moves.
- **Design Patterns:** Implemented using **Prototype**, **Strategy**, and **Simple Factory** patterns for a robust architecture.
- **JSON Export:** Results are exported in a standardized JSON format for evaluation.

## 🛠 Prerequisites

- **Java 11** or higher
- **Maven 3.6+**

## 📦 Installation & Build

```bash
mvn clean package
```
The executable mTSP.jar will be created in the target/ directory.

💻 Usage
Run the program from the terminal using the following parameters:

```bash
java -jar target/mTSP.jar -d <numDepots> -s <numSalesmenPerDepot> [-v]
```

Parameters:

-d: Number of depots (hubs).

-s: Number of salesmen per depot.

-v: (Optional) Verbose mode. If provided, prints city names; otherwise, prints city indices.

Example:

```bash
java -jar target/mTSP.jar -d 4 -s 2 -v
```

🧠 Heuristic Move Operations
The algorithm optimizes the routes by randomly applying one of the following five moves in each iteration:

SwapNodesInRoute: Swaps two cities within the same route.

SwapHubWithNodeInRoute: Replaces a depot's hub with a city from one of its routes.

SwapNodesBetweenRoutes: Swaps two cities between two different routes.

InsertNodeInRoute: Moves a city to a different position in the same route.

InsertNodeBetweenRoutes: Moves a city from one route to another.

📊 Output
The program generates two JSON files upon completion:

solution.json: The best-optimized solution in a standard format.

solution_dXsY.json: Parameters-specific result file for server-side testing.

📝 License
This project was developed as part of the Object-Oriented Programming coursework in Eskisehir Technical University, 
Gradueate School, MSc of Computer Engineering.

Author: Erinç Minareci


