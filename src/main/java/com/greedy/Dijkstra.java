package com.greedy;

import java.util.Arrays;
import java.util.PriorityQueue;

public class Dijkstra {
    static class Node implements Comparable<Node> {
        int vertex, weight;

        Node(int v, int w) {
            vertex = v;
            weight = w;
        }

        public int compareTo(Node other) {
            return Integer.compare(this.weight, other.weight);
        }
    }

    /**
     * Finds the shortest paths from the source vertex to all other vertices.
     * @param graph Adjacency matrix representation of the graph. graph[i][j] is weight from i to j.
     * @param source The starting vertex.
     * @return Array of minimum distances from the source to each vertex.
     */
    public static int[] dijkstra(int[][] graph, int source) {
        int vertices = graph.length;
        int[] distances = new int[vertices];
        Arrays.fill(distances, Integer.MAX_VALUE);
        distances[source] = 0;

        PriorityQueue<Node> pq = new PriorityQueue<>();
        pq.add(new Node(source, 0));

        boolean[] visited = new boolean[vertices];

        while (!pq.isEmpty()) {
            Node u = pq.poll();

            if (visited[u.vertex]) continue;
            visited[u.vertex] = true;

            for (int v = 0; v < vertices; v++) {
                if (graph[u.vertex][v] > 0 && !visited[v]) {
                    if (distances[u.vertex] + graph[u.vertex][v] < distances[v]) {
                        distances[v] = distances[u.vertex] + graph[u.vertex][v];
                        pq.add(new Node(v, distances[v]));
                    }
                }
            }
        }
        return distances;
    }
}
