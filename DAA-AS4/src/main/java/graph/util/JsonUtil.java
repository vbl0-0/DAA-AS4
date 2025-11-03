package graph.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import graph.model.Graph;
import java.io.File;
import java.io.IOException;

public class JsonUtil {
    private static final ObjectMapper mapper = new ObjectMapper();

    public static Graph loadGraph(String filename) throws IOException {
        Graph graph = mapper.readValue(new File(filename), Graph.class);
        graph.initialize();
        return graph;
    }

    public static void saveGraph(Graph graph, String filename) throws IOException {
        mapper.writerWithDefaultPrettyPrinter().writeValue(new File(filename), graph);
    }
}