package model;
import java.util.*;

public class Graph {
    private final int V;
    private final List<Edge> edges;
    private final List<List<Edge>> adj;

    public Graph(int V) {
        this.V = V;
        this.edges = new ArrayList<>();
        this.adj = new ArrayList<>(V);
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }
    }

    public int V() { return V; }
    public int E() { return edges.size(); }
    public List<Edge> edges() { return edges; }
    public List<Edge> adj(int v) { return adj.get(v); }

    public void addEdge(int u, int v, double w) {
        Edge e = new Edge(u, v, w);
        edges.add(e);
        adj.get(u).add(e);
        adj.get(v).add(e);
    }
}
