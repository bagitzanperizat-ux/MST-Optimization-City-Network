package model;
import java.util.Objects;

public class Edge implements Comparable<Edge> {
    public final int u;
    public final int v;
    public final double w;

    public Edge(int u, int v, double w) {
        if (u == v) throw new IllegalArgumentException("Ребро не может соединять вершину саму с собой");
        this.u = Math.min(u, v);
        this.v = Math.max(u, v);
        this.w = w;
    }

    @Override
    public int compareTo(Edge o) {
        return Double.compare(this.w, o.w);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Edge)) return false;
        Edge edge = (Edge) o;
        return u == edge.u && v == edge.v && Double.compare(edge.w, w) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(u, v, w);
    }

    @Override
    public String toString() {
        return String.format("(%d-%d: %.2f)", u, v, w);
    }
}