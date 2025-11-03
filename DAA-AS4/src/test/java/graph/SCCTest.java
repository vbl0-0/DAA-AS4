package graph;

import graph.model.Graph;
import graph.model.Metrics;
import graph.scc.TarjanSCC;
import graph.model.SCCResult;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class SCCTest {

    @Test
    public void testSimpleDAG() {
        Graph graph = new Graph(4, "edge");
        graph.addEdge(0, 1, 1);
        graph.addEdge(1, 2, 1);
        graph.addEdge(2, 3, 1);
        graph.initialize();

        TarjanSCC tarjan = new TarjanSCC(graph, new Metrics());
        SCCResult result = tarjan.findSCCs();
        List<List<Integer>> sccs = result.getSCCs();

        assertEquals(4, sccs.size());
        for (List<Integer> scc : sccs) {
            assertEquals(1, scc.size());
        }
    }

    @Test
    public void testSingleCycle() {
        Graph graph = new Graph(3, "edge");
        graph.addEdge(0, 1, 1);
        graph.addEdge(1, 2, 1);
        graph.addEdge(2, 0, 1);
        graph.initialize();

        TarjanSCC tarjan = new TarjanSCC(graph, new Metrics());
        SCCResult result = tarjan.findSCCs();
        List<List<Integer>> sccs = result.getSCCs();

        assertEquals(1, sccs.size());
        assertEquals(3, sccs.get(0).size());
        assertTrue(sccs.get(0).containsAll(List.of(0, 1, 2)));
    }

    @Test
    public void testMultipleCycles() {
        Graph graph = new Graph(6, "edge");
        // First cycle
        graph.addEdge(0, 1, 1);
        graph.addEdge(1, 2, 1);
        graph.addEdge(2, 0, 1);
        // Second cycle
        graph.addEdge(3, 4, 1);
        graph.addEdge(4, 5, 1);
        graph.addEdge(5, 3, 1);
        graph.initialize();

        TarjanSCC tarjan = new TarjanSCC(graph, new Metrics());
        SCCResult result = tarjan.findSCCs();
        List<List<Integer>> sccs = result.getSCCs();

        assertEquals(2, sccs.size());
        assertEquals(3, sccs.get(0).size());
        assertEquals(3, sccs.get(1).size());
    }

    @Test
    public void testEmptyGraph() {
        Graph graph = new Graph(5, "edge");
        graph.initialize();

        TarjanSCC tarjan = new TarjanSCC(graph, new Metrics());
        SCCResult result = tarjan.findSCCs();
        List<List<Integer>> sccs = result.getSCCs();

        assertEquals(5, sccs.size());
        for (List<Integer> scc : sccs) {
            assertEquals(1, scc.size());
        }
    }
}