package graph.dagsp;

import graph.model.Graph;
import graph.model.Metrics;
import java.util.*;

public class DAGShortestPath {

    public static ShortestPathResult findShortestPaths(Graph graph, int source,
                                                       List<Integer> topoOrder, Metrics metrics) {
        metrics.startTimer();

        int n = graph.getNodeCount();
        int[] dist = new int[n];
        int[] prev = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(prev, -1);
        dist[source] = 0;

        for (int u : topoOrder) {
            if (dist[u] != Integer.MAX_VALUE) {
                for (Graph.Edge edge : graph.getEdges(u)) {
                    metrics.incrementRelaxations();
                    int v = edge.v;
                    int newDist = dist[u] + edge.w;
                    if (newDist < dist[v]) {
                        dist[v] = newDist;
                        prev[v] = u;
                    }
                }
            }
        }

        metrics.stopTimer();
        return new ShortestPathResult(dist, prev, source);
    }

    public static CriticalPathResult findCriticalPath(Graph graph, int source,
                                                      List<Integer> topoOrder, Metrics metrics) {
        metrics.startTimer();

        int n = graph.getNodeCount();
        int[] dist = new int[n];
        int[] prev = new int[n];
        Arrays.fill(dist, Integer.MIN_VALUE);
        Arrays.fill(prev, -1);
        dist[source] = 0;

        for (int u : topoOrder) {
            if (dist[u] != Integer.MIN_VALUE) {
                for (Graph.Edge edge : graph.getEdges(u)) {
                    metrics.incrementRelaxations();
                    int v = edge.v;
                    int newDist = dist[u] + edge.w;
                    if (newDist > dist[v]) {
                        dist[v] = newDist;
                        prev[v] = u;
                    }
                }
            }
        }

        // Find the node with maximum distance
        int maxDist = Integer.MIN_VALUE;
        int endNode = -1;
        for (int i = 0; i < n; i++) {
            if (dist[i] > maxDist && dist[i] != Integer.MIN_VALUE) {
                maxDist = dist[i];
                endNode = i;
            }
        }

        metrics.stopTimer();
        return new CriticalPathResult(dist, prev, source, endNode, maxDist);
    }

    public static class ShortestPathResult {
        public final int[] distances;
        public final int[] predecessors;
        public final int source;

        public ShortestPathResult(int[] distances, int[] predecessors, int source) {
            this.distances = distances;
            this.predecessors = predecessors;
            this.source = source;
        }

        public List<Integer> reconstructPath(int target) {
            if (distances[target] == Integer.MAX_VALUE) {
                return Collections.emptyList();
            }

            List<Integer> path = new ArrayList<>();
            for (int u = target; u != -1; u = predecessors[u]) {
                path.add(u);
            }
            Collections.reverse(path);
            return path;
        }
    }

    public static class CriticalPathResult {
        public final int[] distances;
        public final int[] predecessors;
        public final int source;
        public final int endNode;
        public final int length;

        public CriticalPathResult(int[] distances, int[] predecessors,
                                  int source, int endNode, int length) {
            this.distances = distances;
            this.predecessors = predecessors;
            this.source = source;
            this.endNode = endNode;
            this.length = length;
        }

        public List<Integer> reconstructPath() {
            List<Integer> path = new ArrayList<>();
            for (int u = endNode; u != -1; u = predecessors[u]) {
                path.add(u);
            }
            Collections.reverse(path);
            return path;
        }
    }
}