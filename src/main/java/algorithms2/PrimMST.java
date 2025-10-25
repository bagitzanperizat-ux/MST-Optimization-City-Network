package algorithms2;

import model.Edge;
import model.Graph;

import java.util.*;

public class PrimMST {


    public static double findMST(Graph g) {
        int V = g.V();
        boolean[] visited = new boolean[V];
        PriorityQueue<Edge> pq = new PriorityQueue<>(Comparator.comparingDouble(e -> e.w));

        double totalCost = 0;
        int visitedCount = 0;


        visited[0] = true;
        visitedCount++;

        pq.addAll(g.adj(0));

        while (!pq.isEmpty() && visitedCount < V) {
            Edge edge = pq.poll();
            int nextVertex = !visited[edge.u] ? edge.u : edge.v;

            if (visited[nextVertex]) continue;

            visited[nextVertex] = true;
            visitedCount++;
            totalCost += edge.w;

            for (Edge e : g.adj(nextVertex)) {
                int neighbor = (e.u == nextVertex) ? e.v : e.u;
                if (!visited[neighbor]) {
                    pq.offer(e);
                }
            }
        }

        return totalCost;
    }
}

