package com.greedy;

import org.junit.jupiter.api.Test;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class HuffmanTest {

    @Test
    public void testHuffmanCoding() {
        char[] charArray = { 'a', 'b', 'c', 'd', 'e', 'f' };
        int[] charfreq = { 5, 9, 12, 13, 16, 45 };

        Map<Character, String> codes = Huffman.buildHuffmanTree(charArray, charfreq);

        assertNotNull(codes);
        assertEquals(6, codes.size());

        // Expected lengths based on frequency and standard Huffman tree building
        // 'f' has highest frequency, so length should be shortest.
        assertEquals("0", codes.get('f')); // f: 45
        assertEquals("1100", codes.get('a')); // a: 5
        assertEquals("1101", codes.get('b')); // b: 9
        assertEquals("100", codes.get('c')); // c: 12
        assertEquals("101", codes.get('d')); // d: 13
        assertEquals("111", codes.get('e')); // e: 16
    }
}
