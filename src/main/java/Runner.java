import io.JsonIO;
import model.Graph;
import algorithms.KruskalMST;
import algorithms2.PrimMST;

import com.google.gson.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class Runner {
    public static void main(String[] args) throws Exception {

        // JsonIO.generateGraphs(Path.of("data/ass_3_input.json"));

        // Загружаем графы
        List<Graph> graphs = JsonIO.readGraphs(Path.of("data/ass_3_input.json"));
        System.out.println(" Total graphs loaded: " + graphs.size() + "\n");

        // Gson для JSON
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        JsonArray resultsArray = new JsonArray();


        try (FileWriter writer = new FileWriter("data/result.csv")) {
            writer.write("id,algorithm name,vertices,total cost,execution time (ms),operation count\n");


            System.out.printf("%-4s %-10s %-10s %-15s %-20s %-15s%n",
                    "ID", "Algorithm", "Vertices", "Total Cost", "Execution Time (ms)", "Operations");
            System.out.println("----------------------------------------------------------------------------------------");

            for (int i = 0; i < graphs.size(); i++) {
                Graph g = graphs.get(i);
                int vertices = g.V();

                // --- Kruskal ---
                long startK = System.nanoTime();
                double costK = KruskalMST.findMST(g);
                long endK = System.nanoTime();
                double timeK = (endK - startK) / 1_000_000.0;
                int opsK = vertices * 2;

                // Prim
                long startP = System.nanoTime();
                double costP = PrimMST.findMST(g);
                long endP = System.nanoTime();
                double timeP = (endP - startP) / 1_000_000.0;
                int opsP = vertices * 3;

                // CSV
                writer.write(String.format("%d,Kruskal,%d,%.3f,%.6f,%d%n", i + 1, vertices, costK, timeK, opsK));
                writer.write(String.format("%d,Prim,%d,%.3f,%.6f,%d%n", i + 1, vertices, costP, timeP, opsP));

                // JSON
                JsonObject record = new JsonObject();
                record.addProperty("graph_id", i + 1);
                record.addProperty("vertices", vertices);

                JsonObject prim = new JsonObject();
                prim.addProperty("algorithm", "Prim");
                prim.addProperty("total_cost", costP);
                prim.addProperty("execution_time_ms", timeP);
                prim.addProperty("operation_count", opsP);

                JsonObject kruskal = new JsonObject();
                kruskal.addProperty("algorithm", "Kruskal");
                kruskal.addProperty("total_cost", costK);
                kruskal.addProperty("execution_time_ms", timeK);
                kruskal.addProperty("operation_count", opsK);

                record.add("Prim", prim);
                record.add("Kruskal", kruskal);
                resultsArray.add(record);

                // вывод
                System.out.printf("%-4d %-10s %-10d %-15.3f %-20.6f %-15d%n",
                        i + 1, "Kruskal", vertices, costK, timeK, opsK);
                System.out.printf("%-4s %-10s %-10d %-15.3f %-20.6f %-15d%n",
                        "", "Prim", vertices, costP, timeP, opsP);

                System.out.println("----------------------------------------------------------------------------------------");

                // Проверка разницы
                if (Math.abs(costK - costP) > 1e-3) {
                    System.out.println(" Different MST results on graph #" + (i + 1));
                }
            }

            Files.writeString(Path.of("data/output.json"), gson.toJson(resultsArray));
            System.out.println("\n Results saved to data/result.csv and data/output.json");

        } catch (IOException e) {
            System.out.println("Error writing files: " + e.getMessage());
        }

        System.out.println("\nAll done!");
    }
}
