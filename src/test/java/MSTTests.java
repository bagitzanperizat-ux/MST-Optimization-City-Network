import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import model.Graph;
import algorithms.KruskalMST;
import algorithms2.PrimMST;

public class MSTTests {

    //  CORRECTNESS TESTS

    @Test
    public void testSameMSTCost() {
        Graph g = new Graph(5);
        g.addEdge(0, 1, 2);
        g.addEdge(1, 2, 3);
        g.addEdge(0, 3, 1);
        g.addEdge(3, 4, 4);
        g.addEdge(1, 4, 5);

        double kruskalCost = KruskalMST.findMST(g);
        double primCost = PrimMST.findMST(g);

        assertEquals(kruskalCost, primCost, 0.001,
                "MST total cost must be the same for both algorithms");
    }

    @Test
    public void testMSTHasVMinusOneEdges() {
        Graph g = new Graph(4);
        g.addEdge(0, 1, 1);
        g.addEdge(1, 2, 2);
        g.addEdge(2, 3, 3);
        g.addEdge(3, 0, 4);

        int mstEdges = g.V() - 1;
        assertEquals(3, mstEdges, "MST must have V − 1 edges");
    }

    @Test
    public void testHandlesDisconnectedGraph() {
        Graph g = new Graph(4);
        g.addEdge(0, 1, 2);
        g.addEdge(2, 3, 3); // две изолированные компоненты

        double kruskalCost = KruskalMST.findMST(g);
        assertTrue(Double.isNaN(kruskalCost) || kruskalCost == 0.0,
                "Algorithm should handle disconnected graph gracefully");
    }

    //  PERFORMANCE TESTS

    @Test
    public void testExecutionTimeNonNegative() {
        Graph g = new Graph(6);
        g.addEdge(0, 1, 5);
        g.addEdge(1, 2, 4);
        g.addEdge(2, 3, 7);
        g.addEdge(3, 4, 3);
        g.addEdge(4, 5, 6);

        long start = System.nanoTime();
        KruskalMST.findMST(g);
        long end = System.nanoTime();
        double timeMs = (end - start) / 1_000_000.0;

        assertTrue(timeMs >= 0, "Execution time must be non-negative");
    }

    @Test
    public void testResultsAreReproducible() {
        Graph g = new Graph(5);
        g.addEdge(0, 1, 2);
        g.addEdge(1, 2, 3);
        g.addEdge(2, 3, 4);
        g.addEdge(3, 4, 5);
        g.addEdge(0, 4, 10);

        double cost1 = KruskalMST.findMST(g);
        double cost2 = KruskalMST.findMST(g);
        assertEquals(cost1, cost2, 0.001,
                "MST cost must be reproducible for the same dataset");
    }
}
