package algorithms;

import model.Edge;
import model.Graph;

import java.util.*;

public class KruskalMST {

    // Вспомогательный класс
    private static class DisjointSet {
        int[] parent, rank;

        public DisjointSet(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) parent[i] = i;
        }

        int find(int x) {
            if (parent[x] != x) parent[x] = find(parent[x]);
            return parent[x];
        }

        boolean union(int a, int b) {
            int rootA = find(a);
            int rootB = find(b);
            if (rootA == rootB) return false;

            if (rank[rootA] < rank[rootB]) parent[rootA] = rootB;
            else if (rank[rootA] > rank[rootB]) parent[rootB] = rootA;
            else {
                parent[rootB] = rootA;
                rank[rootA]++;
            }
            return true;
        }
    }


    public static double findMST(Graph g) {
        List<Edge> edges = new ArrayList<>(g.edges());
        edges.sort(Comparator.comparingDouble(e -> e.w));

        DisjointSet ds = new DisjointSet(g.V());
        double totalCost = 0;
        int edgeCount = 0;

        for (Edge e : edges) {
            if (ds.union(e.u, e.v)) {
                totalCost += e.w;
                edgeCount++;
                if (edgeCount == g.V() - 1) break;
            }
        }

        if (edgeCount < g.V() - 1) {
            System.out.println("Graph is disconnected — MST not possible");
            return Double.NaN;

        }
        return totalCost;

    }
}