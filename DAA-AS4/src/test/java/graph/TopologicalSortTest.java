package graph;

import graph.model.Graph;
import graph.model.Metrics;
import graph.topo.KahnTopologicalSort;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class TopologicalSortTest {

    @Test
    public void testSimpleDAG() {
        Graph graph = new Graph(4, "edge");
        graph.addEdge(0, 1, 1);
        graph.addEdge(0, 2, 1);
        graph.addEdge(1, 3, 1);
        graph.addEdge(2, 3, 1);
        graph.initialize();

        List<Integer> order = KahnTopologicalSort.topologicalSort(graph, new Metrics());

        assertEquals(4, order.size());
        assertTrue(order.indexOf(0) < order.indexOf(1));
        assertTrue(order.indexOf(0) < order.indexOf(2));
        assertTrue(order.indexOf(1) < order.indexOf(3));
        assertTrue(order.indexOf(2) < order.indexOf(3));
    }

    @Test
    public void testLinearDAG() {
        Graph graph = new Graph(5, "edge");
        graph.addEdge(0, 1, 1);
        graph.addEdge(1, 2, 1);
        graph.addEdge(2, 3, 1);
        graph.addEdge(3, 4, 1);
        graph.initialize();

        List<Integer> order = KahnTopologicalSort.topologicalSort(graph, new Metrics());

        assertEquals(List.of(0, 1, 2, 3, 4), order);
    }
}