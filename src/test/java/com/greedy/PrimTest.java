package com.greedy;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class PrimTest {

    @Test
    public void testPrimMST() {
        int[][] graph = new int[][] {
                { 0, 2, 0, 6, 0 },
                { 2, 0, 3, 8, 5 },
                { 0, 3, 0, 0, 7 },
                { 6, 8, 0, 0, 9 },
                { 0, 5, 7, 9, 0 }
        };

        int[] parent = Prim.primMST(graph);

        int totalWeight = 0;
        for (int i = 1; i < graph.length; i++) {
            totalWeight += graph[i][parent[i]];
        }

        assertEquals(16, totalWeight, "Total weight of MST should be 16.");
    }
}
