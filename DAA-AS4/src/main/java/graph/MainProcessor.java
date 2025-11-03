package graph;

import graph.scc.TarjanSCC;
import graph.topo.KahnTopologicalSort;
import graph.dagsp.DAGShortestPath;
import graph.model.*;
import graph.util.JsonUtil;
import java.io.IOException;
import java.util.*;

public class MainProcessor {
    private final Graph graph;
    private final Metrics metrics;

    public MainProcessor(Graph graph) {
        this.graph = graph;
        this.metrics = new Metrics();
    }

    public AnalysisResult analyze() {
        AnalysisResult result = new AnalysisResult();

        System.out.println("=== Smart Campus Scheduling Analysis ===");
        System.out.println("Graph: " + graph.getNodeCount() + " nodes, " +
                graph.getAllEdges().size() + " edges");
        System.out.println("Weight model: " + graph.getWeightModel());
        System.out.println("Source node: " + graph.getSource());

        // 1. Find SCCs
        System.out.println("\n1. STRONGLY CONNECTED COMPONENTS (Tarjan's Algorithm)");
        TarjanSCC tarjan = new TarjanSCC(graph, metrics);
        SCCResult sccResult = tarjan.findSCCs();
        result.setSccResult(sccResult);

        printSCCs(sccResult.getSCCs());
        System.out.println("Metrics: " + metrics);
        result.setSccMetrics(metrics.copy());
        metrics.reset();

        // 2. Topological sort on condensation graph
        System.out.println("\n2. TOPOLOGICAL SORT (Kahn's Algorithm)");
        List<Integer> topoOrder = KahnTopologicalSort.topologicalSort(
                sccResult.getCondensationGraph(), metrics);

        System.out.println("Topological order of components: " + topoOrder);
        System.out.println("Metrics: " + metrics);
        result.setTopoMetrics(metrics.copy());
        metrics.reset();

        // 3. Shortest and longest paths in DAG
        System.out.println("\n3. SHORTEST AND LONGEST PATHS IN DAG");

        // Shortest paths from source component
        int sourceComponent = sccResult.getComponentMap()[graph.getSource()];
        DAGShortestPath.ShortestPathResult shortestPaths =
                DAGShortestPath.findShortestPaths(
                        sccResult.getCondensationGraph(),
                        sourceComponent, topoOrder, metrics);

        System.out.println("Shortest paths from component " + sourceComponent + ":");
        for (int i = 0; i < shortestPaths.distances.length; i++) {
            if (shortestPaths.distances[i] != Integer.MAX_VALUE) {
                System.out.printf("  Component %d: distance = %d, path = %s%n",
                        i, shortestPaths.distances[i],
                        shortestPaths.reconstructPath(i));
            }
        }
        System.out.println("Metrics: " + metrics);
        result.setShortestPathMetrics(metrics.copy());
        metrics.reset();

        // Critical path (longest path)
        DAGShortestPath.CriticalPathResult criticalPath =
                DAGShortestPath.findCriticalPath(
                        sccResult.getCondensationGraph(),
                        sourceComponent, topoOrder, metrics);

        System.out.println("Critical path analysis:");
        System.out.println("  Length: " + criticalPath.length);
        System.out.println("  Path through components: " + criticalPath.reconstructPath());
        System.out.println("Metrics: " + metrics);
        result.setCriticalPathMetrics(metrics.copy());

        return result;
    }

    private void printSCCs(List<List<Integer>> sccs) {
        System.out.println("Found " + sccs.size() + " SCCs:");
        for (int i = 0; i < sccs.size(); i++) {
            List<Integer> scc = sccs.get(i);
            System.out.printf("  SCC %d: %s (size: %d)%n", i, scc, scc.size());
        }

        // Print condensation graph info
        System.out.println("Condensation graph: " + sccs.size() + " components");
    }

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Usage: java MainProcessor <graph-file.json>");
            return;
        }

        try {
            Graph graph = JsonUtil.loadGraph(args[0]);
            MainProcessor processor = new MainProcessor(graph);
            processor.analyze();
        } catch (IOException e) {
            System.err.println("Error loading graph: " + e.getMessage());
        }
    }
}