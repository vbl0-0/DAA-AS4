package graph.model;

import java.util.*;

public class AnalysisResult {
    private SCCResult sccResult;
    private Metrics sccMetrics;
    private Metrics topoMetrics;
    private Metrics shortestPathMetrics;
    private Metrics criticalPathMetrics;

    // Getters and setters
    public SCCResult getSccResult() { return sccResult; }
    public void setSccResult(SCCResult sccResult) { this.sccResult = sccResult; }

    public Metrics getSccMetrics() { return sccMetrics; }
    public void setSccMetrics(Metrics sccMetrics) { this.sccMetrics = sccMetrics; }

    public Metrics getTopoMetrics() { return topoMetrics; }
    public void setTopoMetrics(Metrics topoMetrics) { this.topoMetrics = topoMetrics; }

    public Metrics getShortestPathMetrics() { return shortestPathMetrics; }
    public void setShortestPathMetrics(Metrics shortestPathMetrics) {
        this.shortestPathMetrics = shortestPathMetrics;
    }

    public Metrics getCriticalPathMetrics() { return criticalPathMetrics; }
    public void setCriticalPathMetrics(Metrics criticalPathMetrics) {
        this.criticalPathMetrics = criticalPathMetrics;
    }
}