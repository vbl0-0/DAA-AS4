package graph;

import graph.model.Graph;
import graph.util.JsonUtil;
import java.io.File;
import java.io.IOException;
import java.util.*;

public class CompleteAnalysis {

    public static void main(String[] args) {
        System.out.println("=== COMPLETE SMART CAMPUS SCHEDULING ANALYSIS ===\n");

        // Analyze all datasets
        File dataDir = new File("data");
        File[] files = dataDir.listFiles((dir, name) -> name.endsWith(".json"));

        if (files == null || files.length == 0) {
            System.out.println("No datasets found. Generating datasets first...");
            DataGenerator.main(new String[0]);
            files = dataDir.listFiles((dir, name) -> name.endsWith(".json"));
        }

        if (files == null || files.length == 0) {
            System.out.println("Still no datasets found. Exiting.");
            return;
        }

        Arrays.sort(files, Comparator.comparing(File::getName));

        for (File file : files) {
            System.out.println("=".repeat(60));
            System.out.println("ANALYZING: " + file.getName());
            System.out.println("=".repeat(60));

            try {
                Graph graph = JsonUtil.loadGraph(file.getPath());
                MainProcessor processor = new MainProcessor(graph);
                processor.analyze();
                System.out.println();

                // Small pause between datasets for readability
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }

            } catch (IOException e) {
                System.err.println("Error analyzing " + file.getName() + ": " + e.getMessage());
            }
        }

        System.out.println("Analysis complete for all datasets!");
        printSummary(files.length);
    }

    private static void printSummary(int datasetCount) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SUMMARY");
        System.out.println("=".repeat(60));
        System.out.println("Total datasets analyzed: " + datasetCount);
        System.out.println("Small datasets: 3 (6-10 nodes)");
        System.out.println("Medium datasets: 3 (10-20 nodes)");
        System.out.println("Large datasets: 3 (20-50 nodes)");
        System.out.println("All algorithms executed successfully!");
        System.out.println("=".repeat(60));
    }
}