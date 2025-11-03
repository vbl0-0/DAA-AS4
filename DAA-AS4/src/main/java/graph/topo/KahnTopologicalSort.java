package graph.topo;

import graph.model.Graph;
import graph.model.Metrics;
import java.util.*;

public class KahnTopologicalSort {

    public static List<Integer> topologicalSort(Graph graph, Metrics metrics) {
        metrics.startTimer();

        int n = graph.getNodeCount();
        int[] inDegree = new int[n];

        // Calculate in-degrees
        for (int u = 0; u < n; u++) {
            for (Graph.Edge edge : graph.getEdges(u)) {
                inDegree[edge.v]++;
            }
        }

        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
                metrics.incrementKahnPushes();
            }
        }

        List<Integer> topoOrder = new ArrayList<>();
        while (!queue.isEmpty()) {
            int u = queue.poll();
            metrics.incrementKahnPops();
            topoOrder.add(u);

            for (Graph.Edge edge : graph.getEdges(u)) {
                int v = edge.v;
                inDegree[v]--;
                if (inDegree[v] == 0) {
                    queue.offer(v);
                    metrics.incrementKahnPushes();
                }
            }
        }

        metrics.stopTimer();
        return topoOrder;
    }
}