package com.greedy;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class KruskalTest {

    @Test
    public void testKruskalMST() {
        int vertices = 4;
        List<Kruskal.Edge> edges = Arrays.asList(
                new Kruskal.Edge(0, 1, 10),
                new Kruskal.Edge(0, 2, 6),
                new Kruskal.Edge(0, 3, 5),
                new Kruskal.Edge(1, 3, 15),
                new Kruskal.Edge(2, 3, 4));

        List<Kruskal.Edge> mst = Kruskal.kruskalMST(vertices, edges);

        assertEquals(3, mst.size(), "MST should have V-1 edges.");

        int totalWeight = 0;
        for (Kruskal.Edge edge : mst) {
            totalWeight += edge.weight;
        }

        assertEquals(19, totalWeight, "Total weight of MST should be 19.");
    }
}
