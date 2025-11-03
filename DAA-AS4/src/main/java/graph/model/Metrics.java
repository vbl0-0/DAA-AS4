package graph.model;

public class Metrics {
    private long startTime;
    private long endTime;

    // Counters for SCC
    private int dfsVisits;
    private int dfsEdges;

    // Counters for Topological Sort
    private int kahnPushes;
    private int kahnPops;

    // Counters for Shortest Path
    private int relaxations;

    public void startTimer() {
        this.startTime = System.nanoTime();
    }

    public void stopTimer() {
        this.endTime = System.nanoTime();
    }

    public long getElapsedTime() {
        return endTime - startTime;
    }

    public double getElapsedTimeMs() {
        return (endTime - startTime) / 1_000_000.0;
    }

    // Getters and setters
    public void incrementDfsVisits() { this.dfsVisits++; }
    public void incrementDfsEdges() { this.dfsEdges++; }
    public void incrementKahnPushes() { this.kahnPushes++; }
    public void incrementKahnPops() { this.kahnPops++; }
    public void incrementRelaxations() { this.relaxations++; }

    public void addDfsVisits(int count) { this.dfsVisits += count; }
    public void addDfsEdges(int count) { this.dfsEdges += count; }

    public int getDfsVisits() { return dfsVisits; }
    public int getDfsEdges() { return dfsEdges; }
    public int getKahnPushes() { return kahnPushes; }
    public int getKahnPops() { return kahnPops; }
    public int getRelaxations() { return relaxations; }

    public Metrics copy() {
        Metrics copy = new Metrics();
        copy.dfsVisits = this.dfsVisits;
        copy.dfsEdges = this.dfsEdges;
        copy.kahnPushes = this.kahnPushes;
        copy.kahnPops = this.kahnPops;
        copy.relaxations = this.relaxations;
        copy.startTime = this.startTime;
        copy.endTime = this.endTime;
        return copy;
    }

    public void reset() {
        dfsVisits = dfsEdges = kahnPushes = kahnPops = relaxations = 0;
        startTime = endTime = 0;
    }

    @Override
    public String toString() {
        return String.format(
                "Time: %.3fms, DFS Visits: %d, DFS Edges: %d, Kahn Pushes: %d, Kahn Pops: %d, Relaxations: %d",
                getElapsedTimeMs(), dfsVisits, dfsEdges, kahnPushes, kahnPops, relaxations
        );
    }
}