package graph;

import graph.model.Graph;
import graph.model.Metrics;
import graph.dagsp.DAGShortestPath;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class DAGShortestPathTest {

    @Test
    public void testShortestPath() {
        Graph graph = new Graph(6, "edge");
        graph.addEdge(0, 1, 5);
        graph.addEdge(0, 2, 3);
        graph.addEdge(1, 3, 6);
        graph.addEdge(1, 2, 2);
        graph.addEdge(2, 4, 4);
        graph.addEdge(2, 5, 2);
        graph.addEdge(2, 3, 7);
        graph.addEdge(3, 4, -1);
        graph.addEdge(4, 5, -2);
        graph.initialize();

        List<Integer> topoOrder = List.of(0, 1, 2, 3, 4, 5);
        DAGShortestPath.ShortestPathResult result =
                DAGShortestPath.findShortestPaths(graph, 0, topoOrder, new Metrics());

        assertEquals(0, result.distances[0]);
        assertEquals(5, result.distances[1]);
        assertEquals(3, result.distances[2]);
        assertEquals(10, result.distances[3]); // 0->2->3 = 3+7=10
        assertEquals(7, result.distances[4]); // 0->2->4 = 3+4=7
        assertEquals(5, result.distances[5]); // 0->2->5 = 3+2=5
    }

    @Test
    public void testCriticalPath() {
        Graph graph = new Graph(5, "edge");
        graph.addEdge(0, 1, 3);
        graph.addEdge(0, 2, 2);
        graph.addEdge(1, 3, 4);
        graph.addEdge(2, 3, 1);
        graph.addEdge(3, 4, 5);
        graph.initialize();

        List<Integer> topoOrder = List.of(0, 1, 2, 3, 4);
        DAGShortestPath.CriticalPathResult result =
                DAGShortestPath.findCriticalPath(graph, 0, topoOrder, new Metrics());

        assertEquals(12, result.length); // 0->1->3->4 = 3+4+5=12
        assertEquals(List.of(0, 1, 3, 4), result.reconstructPath());
    }
}