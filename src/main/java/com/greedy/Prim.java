package com.greedy;

import java.util.Arrays;

public class Prim {

    /**
     * Prim's algorithm to find the Minimum Spanning Tree.
     * 
     * @param graph Adjacency matrix representation of the graph.
     * @return Array representing the constructed MST where parent[i] is the parent
     *         of i in MST.
     */
    public static int[] primMST(int[][] graph) {
        int vertices = graph.length;
        int[] parent = new int[vertices];
        int[] key = new int[vertices];
        boolean[] mstSet = new boolean[vertices];

        Arrays.fill(key, Integer.MAX_VALUE);

        // Start from first vertex
        key[0] = 0;
        parent[0] = -1; // First node is always root of MST

        for (int count = 0; count < vertices - 1; count++) {
            int u = minKey(key, mstSet, vertices);
            mstSet[u] = true;

            for (int v = 0; v < vertices; v++) {
                if (graph[u][v] != 0 && !mstSet[v] && graph[u][v] < key[v]) {
                    parent[v] = u;
                    key[v] = graph[u][v];
                }
            }
        }

        return parent;
    }

    private static int minKey(int[] key, boolean[] mstSet, int vertices) {
        int min = Integer.MAX_VALUE, min_index = -1;

        for (int v = 0; v < vertices; v++) {
            if (!mstSet[v] && key[v] < min) {
                min = key[v];
                min_index = v;
            }
        }

        return min_index;
    }
}
