package io;

import com.google.gson.*;
import model.Edge;
import model.Graph;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class JsonIO {

    //  READ GRAPHS
    public static List<Graph> readGraphs(Path path) throws IOException {
        String json = Files.readString(path, StandardCharsets.UTF_8);
        JsonObject root = JsonParser.parseString(json).getAsJsonObject();
        JsonArray graphsArray = root.getAsJsonArray("graphs");

        List<Graph> graphs = new ArrayList<>();

        for (JsonElement gElem : graphsArray) {
            JsonObject gObj = gElem.getAsJsonObject();

            JsonArray nodesArray = gObj.getAsJsonArray("nodes");
            List<String> nodes = new ArrayList<>();
            for (JsonElement n : nodesArray) {
                nodes.add(n.getAsString());
            }

            // Map names to indices
            Map<String, Integer> nameToIndex = new HashMap<>();
            for (int i = 0; i < nodes.size(); i++) {
                nameToIndex.put(nodes.get(i), i);
            }

            Graph graph = new Graph(nodes.size());

            // Read edges
            JsonArray edgesArray = gObj.getAsJsonArray("edges");
            for (JsonElement eElem : edgesArray) {
                JsonObject eObj = eElem.getAsJsonObject();
                String from = eObj.get("from").getAsString();
                String to = eObj.get("to").getAsString();
                double weight = eObj.get("weight").getAsDouble();

                int u = nameToIndex.get(from);
                int v = nameToIndex.get(to);
                graph.addEdge(u, v, weight);
            }

            graphs.add(graph);
        }

        return graphs;
    }

    // GENERATE RANDOM
    public static void generateGraphs(Path outputPath) throws IOException {
        Random random = new Random();
        JsonObject root = new JsonObject();
        JsonArray graphsArray = new JsonArray();

        int[][] categories = {
                {5, 5, 30},      // small
                {10, 30, 300},   // medium
                {10, 300, 1000}, // large
                {3, 1000, 2000}  // extra large
        };

        int idCounter = 1;

        for (int[] cat : categories) {
            int count = cat[0];
            int minV = cat[1];
            int maxV = cat[2];

            for (int i = 0; i < count; i++) {
                int vertices = random.nextInt(maxV - minV + 1) + minV;
                JsonObject graph = new JsonObject();
                graph.addProperty("id", idCounter++);

                // Вершины
                JsonArray nodes = new JsonArray();
                for (int v = 0; v < vertices; v++) {
                    nodes.add("N" + v);
                }
                graph.add("nodes", nodes);

                // Рёбра
                JsonArray edges = new JsonArray();
                Set<String> existingEdges = new HashSet<>();

                // ограничение количества рёбер
                int edgeCount = Math.min(vertices * 2, 2000);

                while (edges.size() < edgeCount) {
                    int from = random.nextInt(vertices);
                    int to = random.nextInt(vertices);
                    if (from == to) continue; // без петель


                    String edgeKey = from < to ? from + "-" + to : to + "-" + from;
                    if (existingEdges.contains(edgeKey)) continue; // пропускаем дубликаты
                    existingEdges.add(edgeKey);

                    double weight = 1 + random.nextInt(50);

                    JsonObject edge = new JsonObject();
                    edge.addProperty("from", "N" + from);
                    edge.addProperty("to", "N" + to);
                    edge.addProperty("weight", weight);
                    edges.add(edge);
                }

                graph.add("edges", edges);
                graphsArray.add(graph);
            }
        }

        root.add("graphs", graphsArray);

        Files.writeString(outputPath,
                new GsonBuilder().setPrettyPrinting().create().toJson(root),
                StandardCharsets.UTF_8);

        System.out.println("Graphs generated and saved to: " + outputPath);
    }
}
