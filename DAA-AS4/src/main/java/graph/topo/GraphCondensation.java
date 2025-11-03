package graph.topo;

import graph.model.Graph;
import graph.model.Metrics;
import java.util.*;

public class GraphCondensation {
    private Graph originalGraph;
    private List<List<Integer>> sccs;
    private Graph condensationGraph;
    private int[] componentMap;
    private Metrics metrics;

    public GraphCondensation(Graph graph, List<List<Integer>> sccs, Metrics metrics) {
        this.originalGraph = graph;
        this.sccs = sccs;
        this.metrics = metrics;
        this.componentMap = new int[graph.getNodeCount()];
        buildComponentMap();
        buildCondensationGraph();
    }

    private void buildComponentMap() {
        for (int i = 0; i < sccs.size(); i++) {
            for (int node : sccs.get(i)) {
                componentMap[node] = i;
            }
        }
    }

    private void buildCondensationGraph() {
        condensationGraph = new Graph(sccs.size(), originalGraph.getWeightModel());

        // For edge weight model, we need to handle weights appropriately
        Set<String> addedEdges = new HashSet<>();

        for (int u = 0; u < originalGraph.getNodeCount(); u++) {
            for (Graph.Edge edge : originalGraph.getEdges(u)) {
                int v = edge.v;
                int compU = componentMap[u];
                int compV = componentMap[v];

                if (compU != compV) {
                    String edgeKey = compU + "->" + compV;
                    if (!addedEdges.contains(edgeKey)) {
                        condensationGraph.addEdge(compU, compV, edge.w);
                        addedEdges.add(edgeKey);
                    }
                }
            }
        }

        condensationGraph.initialize();
    }

    public Graph getCondensationGraph() {
        return condensationGraph;
    }

    public int[] getComponentMap() {
        return componentMap;
    }

    public List<Integer> getTopologicalOrder() {
        return KahnTopologicalSort.topologicalSort(condensationGraph, metrics);
    }
}