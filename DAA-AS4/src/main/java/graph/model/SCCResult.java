package graph.model;

import java.util.*;

public class SCCResult {
    private final List<List<Integer>> sccs;
    private final Graph condensationGraph;
    private final int[] componentMap;

    public SCCResult(List<List<Integer>> sccs, Graph condensationGraph, int[] componentMap) {
        this.sccs = sccs;
        this.condensationGraph = condensationGraph;
        this.componentMap = componentMap;
    }

    public List<List<Integer>> getSCCs() { return sccs; }
    public Graph getCondensationGraph() { return condensationGraph; }
    public int[] getComponentMap() { return componentMap; }

    public List<Integer> getTopologicalOrder() {
        List<Integer> order = new ArrayList<>();
        for (int i = 0; i < sccs.size(); i++) {
            order.add(i);
        }
        return order;
    }
}