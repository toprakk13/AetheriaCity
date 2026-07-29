# 🏙️ AetheriaCity: Smart City Graph Optimization & Containment Engine

**AetheriaCity** is an advanced Java-based graph analysis and infrastructure management engine designed to model, analyze, and optimize critical urban networks of a futuristic metropolis. 

It leverages fundamental **Graph Theory** and **Network Flow Algorithms** to tackle real-world urban engineering challenges, ranging from power grid connectivity to bio-containment protocols.

---

## 📌 Problem Domains & Modules

The system models city infrastructure across four core modules:
### ⚡ Module Breakdown
1. **PART A — Power Grid Optimization (`PowerGrid.java`)**
   * **Problem:** Connect all city districts with electrical grid cables at minimum cost while ensuring total grid connectivity.
   * **Algorithms:** Graph Connectivity Inspection via **DFS** and Minimum Spanning Tree (MST) computation via **Kruskal's Algorithm** (Disjoint-set/Union-Find approach).

2. **PART B — Master Boot Sequence (`BootSequence.java`)**
   * **Problem:** Resolve complex boot dependency orders across city sub-systems and detect potential circular references (deadlocks).
   * **Algorithms:** Cycle Detection & Topological Ordering via **Depth-First Search (DFS)** on Directed Graphs (Digraph).

3. **PART C — Secure Communication Hubs (`CommHubs.java`)**
   * **Problem:** Identify strongly connected high-interaction zones within the city's fiber-optic communications network.
   * **Algorithms:** **Kosaraju-Sharir Strongly Connected Components (SCC)** algorithm utilizing digraph transposition and multi-pass DFS finish time stacks.

4. **PART D — Bio-Leak Containment Protocol (`BioLeakContainment.java`)**
   * **Problem:** Simulate hazardous material diffusion from a source leak and structure multi-layered priority evacuation zones.
   * **Algorithms:** Reachability analysis via **Iterative DFS** and distance-based evacuation layering via **Breadth-First Search (BFS)**.

---

## 🏗️ Algorithmic & Data Structure Highlights

| Task / Problem | Algorithmic Approach | Data Structures Used | Complexity |
| :--- | :--- | :--- | :--- |
| **Grid Connectivity** | Undirected DFS Traversal | `Graph`, `Bag<Edge>`, `boolean[]` | $O(V + E)$ |
| **Minimum Spanning Tree** | Kruskal's Algorithm | `Edge`, Min-Priority Queue / Array Sorting | $O(E \log E)$ |
| **Topological Boot Order** | Post-order DFS + Cycle Detection | `Digraph`, `Stack`, Recursion Stack tracking | $O(V + E)$ |
| **SCC Identification** | Kosaraju-Sharir Algorithm | Transposed `Digraph`, `Stack`, Visited Bit-sets | $O(V + E)$ |
| **Contamination Reach** | Graph Reachability | `Stack`, Visited Markers | $O(V + E)$ |
| **Evacuation Priority** | Layered BFS Traversal | `Queue`, Distance Arrays, Layer Arrays | $O(V + E)$ |

---
