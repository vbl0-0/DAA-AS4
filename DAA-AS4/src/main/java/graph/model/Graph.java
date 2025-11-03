package graph.model;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.*;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Graph {
    @JsonProperty("directed")
    private boolean directed;

    @JsonProperty("n")
    private int n;

    @JsonProperty("edges")
    private List<Edge> edges;

    @JsonProperty("source")
    private int source;

    @JsonProperty("weight_model")
    private String weightModel;

    // Transient fields for internal representation
    private transient List<List<Edge>> adjList;
    private transient Map<Integer, Integer> nodeDurations;

    public Graph() {
        this.edges = new ArrayList<>();
    }

    public Graph(int n, String weightModel) {
        this.n = n;
        this.weightModel = weightModel;
        this.directed = true;
        this.edges = new ArrayList<>();
        this.adjList = new ArrayList<>();
        this.nodeDurations = new HashMap<>();

        for (int i = 0; i < n; i++) {
            adjList.add(new ArrayList<>());
        }
    }

    public void initialize() {
        this.adjList = new ArrayList<>();
        this.nodeDurations = new HashMap<>();

        for (int i = 0; i < n; i++) {
            adjList.add(new ArrayList<>());
        }

        for (Edge edge : edges) {
            adjList.get(edge.u).add(edge);
        }
    }

    public void addEdge(int u, int v, int w) {
        Edge edge = new Edge(u, v, w);
        edges.add(edge);
        if (adjList != null && u < adjList.size()) {
            adjList.get(u).add(edge);
        }
    }

    public void setNodeDuration(int node, int duration) {
        nodeDurations.put(node, duration);
    }

    public void setSource(int source) {
        this.source = source;
    }

    public List<Edge> getEdges(int u) {
        return adjList.get(u);
    }

    public List<Integer> getNodes() {
        List<Integer> nodes = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            nodes.add(i);
        }
        return nodes;
    }

    public int getNodeCount() { return n; }
    public String getWeightModel() { return weightModel; }
    public int getSource() { return source; }
    public boolean isDirected() { return directed; }
    public List<Edge> getAllEdges() { return edges; }

    public Integer getNodeDuration(int node) {
        return nodeDurations.getOrDefault(node, 0);
    }

    public Graph getTranspose() {
        Graph transpose = new Graph(n, weightModel);
        for (Edge edge : edges) {
            transpose.addEdge(edge.v, edge.u, edge.w);
        }
        transpose.initialize();
        return transpose;
    }

    public static class Edge {
        @JsonProperty("u")
        public int u;

        @JsonProperty("v")
        public int v;

        @JsonProperty("w")
        public int w;

        public Edge() {}

        public Edge(int u, int v, int w) {
            this.u = u;
            this.v = v;
            this.w = w;
        }

        @Override
        public String toString() {
            return String.format("(%d -> %d, w=%d)", u, v, w);
        }
    }
}