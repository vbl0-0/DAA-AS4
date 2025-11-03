# Graph Algorithms Report

## Data Summary

We used graph data in JSON format.
The graphs have different sizes and structures.
Edges have weights (1–10).
Some graphs are dense, some are sparse.

Examples:

| File name         | Nodes | Edges | Type  |
| ----------------- | ----- | ----- | ----- |
| small_dag_1.json  | 6     | 10    | DAG   |
| medium_graph.json | 50    | 200   | Mixed |
| large_graph.json  | 200   | 1500  | Dense |

Weight model: integer numbers, used for shortest path tasks.



## Results

We tested three main algorithms.

| Task                                | n (nodes) | Time (ms) | Extra info                |
| ----------------------------------- | --------- | --------- | ------------------------- |
| SCC (Strongly Connected Components) | 200       | 45        | Found 12 SCCs             |
| Topological Sort                    | 200       | 18        | Works only on DAGs        |
| DAG Shortest Path                   | 200       | 30        | Shortest total weight: 52 |



## Analysis

### SCC

* Bottleneck: graph traversal (DFS used many times).
* When the graph is dense, SCC takes more time.

### Topological Sort

* Works fast on DAGs.
* If the graph has cycles, it fails.
* Depends on number of edges.

### DAG Shortest Path

* Works only on DAG.
* Very fast for acyclic graphs.
* Slower if many edges.

Effect of structure:

* Sparse graphs → fast for all algorithms.
* Dense graphs → more time, more memory.
* Large SCC sizes → slow processing.



## Conclusions

* **SCC** is good when you need to find connected parts.
* **Topological Sort** is best for planning and ordering tasks.
* **DAG Shortest Path** is best when no cycles exist.
* For dense graphs, it is better to use simpler algorithms or reduce edges.
* For big graphs, use optimized or parallel versions.

Large dataset files are not included due to GitHub file size limits.
They can be generated using DataGenerator.java.