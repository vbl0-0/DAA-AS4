package graph.scc;

import graph.model.Graph;
import graph.model.Metrics;
import graph.model.SCCResult;
import java.util.*;

public class TarjanSCC {
    private int index;
    private int[] indices;
    private int[] lowLinks;
    private boolean[] onStack;
    private Stack<Integer> stack;
    private List<List<Integer>> sccs;
    private Graph graph;
    private Metrics metrics;

    public TarjanSCC(Graph graph, Metrics metrics) {
        this.graph = graph;
        this.metrics = metrics;
    }

    public SCCResult findSCCs() {
        metrics.startTimer();

        int n = graph.getNodeCount();
        this.index = 0;
        this.indices = new int[n];
        this.lowLinks = new int[n];
        this.onStack = new boolean[n];
        this.stack = new Stack<>();
        this.sccs = new ArrayList<>();
        Arrays.fill(indices, -1);

        for (int node : graph.getNodes()) {
            if (indices[node] == -1) {
                strongConnect(node);
            }
        }

        metrics.stopTimer();

        // Build condensation graph
        Graph condensationGraph = buildCondensationGraph();

        return new SCCResult(sccs, condensationGraph, buildComponentMap());
    }

    private void strongConnect(int u) {
        metrics.incrementDfsVisits();

        indices[u] = index;
        lowLinks[u] = index;
        index++;
        stack.push(u);
        onStack[u] = true;

        for (Graph.Edge edge : graph.getEdges(u)) {
            metrics.incrementDfsEdges();
            int v = edge.v;

            if (indices[v] == -1) {
                strongConnect(v);
                lowLinks[u] = Math.min(lowLinks[u], lowLinks[v]);
            } else if (onStack[v]) {
                lowLinks[u] = Math.min(lowLinks[u], indices[v]);
            }
        }

        if (lowLinks[u] == indices[u]) {
            List<Integer> scc = new ArrayList<>();
            int w;
            do {
                w = stack.pop();
                onStack[w] = false;
                scc.add(w);
            } while (w != u);
            sccs.add(scc);
        }
    }

    private Graph buildCondensationGraph() {
        int[] componentMap = buildComponentMap();
        Graph condensation = new Graph(sccs.size(), graph.getWeightModel());

        Set<String> addedEdges = new HashSet<>();

        for (Graph.Edge edge : graph.getAllEdges()) {
            int compU = componentMap[edge.u];
            int compV = componentMap[edge.v];

            if (compU != compV) {
                String edgeKey = compU + "->" + compV;
                if (!addedEdges.contains(edgeKey)) {
                    condensation.addEdge(compU, compV, edge.w);
                    addedEdges.add(edgeKey);
                }
            }
        }

        condensation.initialize();
        return condensation;
    }

    private int[] buildComponentMap() {
        int[] componentMap = new int[graph.getNodeCount()];
        for (int i = 0; i < sccs.size(); i++) {
            for (int node : sccs.get(i)) {
                componentMap[node] = i;
            }
        }
        return componentMap;
    }
}