package com.greedy;

import java.util.PriorityQueue;
import java.util.Map;
import java.util.HashMap;

public class Huffman {

    public static class HuffmanNode implements Comparable<HuffmanNode> {
        public int data;
        public char c;
        public HuffmanNode left;
        public HuffmanNode right;

        public int compareTo(HuffmanNode other) {
            return this.data - other.data;
        }
    }

    /**
     * Builds the Huffman Tree and returns the generated prefix codes.
     * 
     * @param chars    Array of characters.
     * @param charfreq Array of frequencies for the corresponding characters.
     * @return Map containing characters and their corresponding Huffman codes.
     */
    public static Map<Character, String> buildHuffmanTree(char[] chars, int[] charfreq) {
        int n = chars.length;
        PriorityQueue<HuffmanNode> pq = new PriorityQueue<>(n);

        for (int i = 0; i < n; i++) {
            HuffmanNode hn = new HuffmanNode();
            hn.c = chars[i];
            hn.data = charfreq[i];
            hn.left = null;
            hn.right = null;
            pq.add(hn);
        }

        HuffmanNode root = null;

        while (pq.size() > 1) {
            HuffmanNode x = pq.poll();
            HuffmanNode y = pq.poll();

            HuffmanNode f = new HuffmanNode();
            f.data = x.data + y.data;
            f.c = '-';
            f.left = x;
            f.right = y;
            root = f;

            pq.add(f);
        }

        Map<Character, String> huffmanCodes = new HashMap<>();
        generateCodes(root, "", huffmanCodes);
        return huffmanCodes;
    }

    private static void generateCodes(HuffmanNode root, String code, Map<Character, String> huffmanCodes) {
        // Base case: leaf node
        if (root.left == null && root.right == null && Character.isLetterOrDigit(root.c)) {
            huffmanCodes.put(root.c, code);
            return;
        }

        if (root.left != null) {
            generateCodes(root.left, code + "0", huffmanCodes);
        }
        if (root.right != null) {
            generateCodes(root.right, code + "1", huffmanCodes);
        }
    }
}
