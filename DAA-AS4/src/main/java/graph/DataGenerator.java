package graph;

import graph.model.Graph;
import graph.util.JsonUtil;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.*;


public class DataGenerator {
    private static final Random RANDOM = new Random(42);

    public static void main(String[] args) {
        generateAllDatasets();
        System.out.println("All datasets generated successfully!");
    }

    public static void generateAllDatasets() {
        // Small datasets (6-10 nodes)
        generateSmallDataset1();
        generateSmallDataset2();
        generateSmallDataset3();

        // Medium datasets (10-20 nodes)
        generateMediumDataset1();
        generateMediumDataset2();
        generateMediumDataset3();

        // Large datasets (20-50 nodes)
        generateLargeDataset1();
        generateLargeDataset2();
        generateLargeDataset3();
    }

    private static void generateSmallDataset1() {
        // Simple DAG - no cycles
        Graph graph = new Graph(8, "edge");
        graph.addEdge(0, 1, 3);
        graph.addEdge(1, 2, 2);
        graph.addEdge(2, 3, 4);
        graph.addEdge(4, 5, 2);
        graph.addEdge(5, 6, 5);
        graph.addEdge(6, 7, 1);
        graph.setSource(0);
        saveGraph(graph, "data/small_dag_1.json");
    }

    private static void generateSmallDataset2() {
        // Graph with one cycle
        Graph graph = new Graph(7, "edge");
        graph.addEdge(0, 1, 2);
        graph.addEdge(1, 2, 3);
        graph.addEdge(2, 0, 1); // Cycle 0-1-2
        graph.addEdge(2, 3, 4);
        graph.addEdge(4, 5, 1);
        graph.addEdge(5, 6, 2);
        graph.addEdge(3, 6, 3);
        graph.setSource(0);
        saveGraph(graph, "data/small_cyclic_1.json");
    }

    private static void generateSmallDataset3() {
        // Mixed structure with multiple SCCs
        Graph graph = new Graph(10, "edge");
        // First cycle
        graph.addEdge(0, 1, 1);
        graph.addEdge(1, 2, 2);
        graph.addEdge(2, 0, 3);
        // Second cycle
        graph.addEdge(3, 4, 1);
        graph.addEdge(4, 5, 2);
        graph.addEdge(5, 3, 1);
        // DAG structure
        graph.addEdge(0, 3, 2);
        graph.addEdge(2, 6, 1);
        graph.addEdge(6, 7, 3);
        graph.addEdge(7, 8, 2);
        graph.addEdge(8, 9, 1);
        graph.addEdge(5, 9, 4);
        graph.setSource(0);
        saveGraph(graph, "data/small_mixed_1.json");
    }

    private static void generateMediumDataset1() {
        // Medium mixed graph with multiple cycles
        Graph graph = new Graph(15, "edge");

        // Create cycles
        graph.addEdge(0, 1, 2); graph.addEdge(1, 2, 3); graph.addEdge(2, 0, 1);
        graph.addEdge(3, 4, 1); graph.addEdge(4, 5, 2); graph.addEdge(5, 3, 1);
        graph.addEdge(6, 7, 3); graph.addEdge(7, 8, 2); graph.addEdge(8, 6, 1);

        // Connect components
        graph.addEdge(2, 3, 2);
        graph.addEdge(5, 6, 3);
        graph.addEdge(8, 9, 1);

        // Add some DAG structure
        graph.addEdge(9, 10, 2);
        graph.addEdge(10, 11, 3);
        graph.addEdge(11, 12, 1);
        graph.addEdge(12, 13, 2);
        graph.addEdge(13, 14, 1);

        // Add cross edges
        graph.addEdge(1, 10, 2);
        graph.addEdge(4, 11, 1);
        graph.addEdge(7, 14, 3);

        graph.setSource(0);
        saveGraph(graph, "data/medium_mixed_1.json");
    }

    private static void generateMediumDataset2() {
        Graph graph = new Graph(12, "edge");


        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 6; j++) {
                if (i != j && RANDOM.nextDouble() < 0.4) {
                    graph.addEdge(i, j, RANDOM.nextInt(5) + 1);
                }
            }
        }


        for (int i = 6; i < 12; i++) {
            for (int j = 0; j < 12; j++) {
                if (i != j && RANDOM.nextDouble() < 0.3) {
                    graph.addEdge(i, j, RANDOM.nextInt(5) + 1);
                }
            }
        }

        graph.setSource(0);
        saveGraph(graph, "data/medium_dense_1.json");
    }

    private static void generateMediumDataset3() {
        Graph graph = new Graph(18, "edge");


        for (int i = 0; i < 15; i++) {
            for (int j = i + 1; j < Math.min(i + 4, 15); j++) {
                if (RANDOM.nextDouble() < 0.6) {
                    graph.addEdge(i, j, RANDOM.nextInt(4) + 1);
                }
            }
        }

        // Add a few cycles
        graph.addEdge(5, 3, 2);
        graph.addEdge(10, 8, 1);
        graph.addEdge(15, 16, 2);
        graph.addEdge(16, 17, 1);
        graph.addEdge(17, 15, 3);

        // Connect cycles to main DAG
        graph.addEdge(12, 15, 2);
        graph.addEdge(7, 16, 1);

        graph.setSource(0);
        saveGraph(graph, "data/medium_sparse_1.json");
    }

    private static void generateLargeDataset1() {
        Graph graph = new Graph(35, "edge");


        createSCCCluster(graph, 0, 4, 5);
        createSCCCluster(graph, 5, 4, 5);
        createSCCCluster(graph, 10, 3, 4);
        createSCCCluster(graph, 14, 5, 6);


        connectClusters(graph, new int[]{0, 5, 10, 14}, new int[]{5, 4, 3, 5});


        for (int i = 20; i < 30; i++) {
            graph.addEdge(i, i + 1, RANDOM.nextInt(3) + 1);
        }


        graph.addEdge(4, 20, 2);
        graph.addEdge(9, 25, 1);
        graph.addEdge(13, 28, 3);


        for (int i = 30; i < 35; i++) {
            for (int j = 0; j < 35; j++) {
                if (i != j && RANDOM.nextDouble() < 0.1) {
                    graph.addEdge(i, j, RANDOM.nextInt(4) + 1);
                }
            }
        }

        graph.setSource(0);
        saveGraph(graph, "data/large_complex_1.json");
    }

    private static void generateLargeDataset2() {

        Graph graph = new Graph(50, "edge");


        for (int i = 0; i < 40; i++) {
            int edgesFromNode = RANDOM.nextInt(3) + 1;
            for (int j = 0; j < edgesFromNode; j++) {
                int target = i + RANDOM.nextInt(10) + 1;
                if (target < 50) {
                    graph.addEdge(i, target, RANDOM.nextInt(5) + 1);
                }
            }
        }


        graph.addEdge(45, 46, 2);
        graph.addEdge(46, 47, 1);
        graph.addEdge(47, 45, 3);

        graph.addEdge(30, 31, 1);
        graph.addEdge(31, 32, 2);
        graph.addEdge(32, 30, 1);

        graph.setSource(0);
        saveGraph(graph, "data/large_sparse_1.json");
    }

    private static void generateLargeDataset3() {

        Graph graph = new Graph(25, "edge"); // Smaller but denser


        for (int i = 0; i < 25; i++) {
            for (int j = 0; j < 25; j++) {
                if (i != j && RANDOM.nextDouble() < 0.4) {
                    graph.addEdge(i, j, RANDOM.nextInt(5) + 1);
                }
            }
        }

        graph.setSource(0);
        saveGraph(graph, "data/large_dense_1.json");
    }

    private static void createSCCCluster(Graph graph, int start, int size, int density) {
        for (int i = start; i < start + size; i++) {
            for (int j = start; j < start + size; j++) {
                if (i != j && RANDOM.nextDouble() < (density / 10.0)) {
                    graph.addEdge(i, j, RANDOM.nextInt(5) + 1);
                }
            }
        }
    }

    private static void connectClusters(Graph graph, int[] starts, int[] sizes) {
        for (int i = 0; i < starts.length - 1; i++) {
            for (int j = i + 1; j < starts.length; j++) {
                if (RANDOM.nextDouble() < 0.7) {
                    int from = starts[i] + RANDOM.nextInt(sizes[i]);
                    int to = starts[j] + RANDOM.nextInt(sizes[j]);
                    graph.addEdge(from, to, RANDOM.nextInt(4) + 1);
                }
            }
        }
    }

    private static void saveGraph(Graph graph, String filename) {
        try {
            File file = new File(filename);
            file.getParentFile().mkdirs();  // Эта строка создаст папку data

            PrintWriter writer = new PrintWriter(file);
            writer.println("{");
            writer.println("  \"directed\": true,");
            writer.println("  \"n\": " + graph.getNodeCount() + ",");
            writer.println("  \"edges\": [");

            List<String> edges = new ArrayList<>();
            for (int u = 0; u < graph.getNodeCount(); u++) {
                for (Graph.Edge edge : graph.getEdges(u)) {
                    edges.add(String.format("    {\"u\": %d, \"v\": %d, \"w\": %d}",
                            edge.u, edge.v, edge.w));
                }
            }
            writer.println(String.join(",\n", edges));

            writer.println("  ],");
            writer.println("  \"source\": " + graph.getSource() + ",");
            writer.println("  \"weight_model\": \"edge\"");
            writer.println("}");
            writer.close();

            System.out.println("Saved: " + filename);

        } catch (IOException e) {
            System.err.println("Error saving graph to " + filename + ": " + e.getMessage());
        }
    }
}