package com.greedy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Kruskal {

    public static class Edge implements Comparable<Edge> {
        public int source, destination, weight;

        public Edge(int src, int dest, int w) {
            source = src;
            destination = dest;
            weight = w;
        }

        public int compareTo(Edge other) {
            return Integer.compare(this.weight, other.weight);
        }
    }

    static class DisjointSet {
        int[] parent, rank;

        DisjointSet(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
                rank[i] = 0;
            }
        }

        int find(int i) {
            if (parent[i] != i) {
                parent[i] = find(parent[i]); // Path compression
            }
            return parent[i];
        }

        void union(int x, int y) {
            int rootX = find(x);
            int rootY = find(y);

            if (rootX != rootY) {
                if (rank[rootX] < rank[rootY]) {
                    parent[rootX] = rootY;
                } else if (rank[rootX] > rank[rootY]) {
                    parent[rootY] = rootX;
                } else {
                    parent[rootY] = rootX;
                    rank[rootX]++;
                }
            }
        }
    }

    /**
     * Kruskal's algorithm to find the Minimum Spanning Tree.
     * 
     * @param vertices Number of vertices in the graph.
     * @param edges    List of all edges in the graph.
     * @return List of edges in the MST.
     */
    public static List<Edge> kruskalMST(int vertices, List<Edge> edges) {
        List<Edge> mst = new ArrayList<>();
        DisjointSet ds = new DisjointSet(vertices);

        Collections.sort(edges);

        for (Edge edge : edges) {
            int rootSrc = ds.find(edge.source);
            int rootDest = ds.find(edge.destination);

            if (rootSrc != rootDest) {
                mst.add(edge);
                ds.union(rootSrc, rootDest);
            }
        }

        return mst;
    }
}
