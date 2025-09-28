package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.Random;

class DeterministicSelectTest {

    @Test
    void testTinyArray() {
        int[] arr = {7, 2, 5};
        int result = DeterministicSelect.select(arr, 1);
        assertEquals(5, result); // sorted {2,5,7}, k=1 → 5
    }

    @Test
    void testDuplicates() {
        int[] arr = {4, 4, 4, 4, 4};
        int result = DeterministicSelect.select(arr, 2);
        assertEquals(4, result); // always 4
    }

    @Test
    void testNormalCase() {
        int[] arr = {9, 1, 7, 3, 5};
        int result = DeterministicSelect.select(arr, 2);
        assertEquals(5, result); // sorted {1,3,5,7,9}, k=2 → 5
    }

    @Test
    void testSimple() {
        int[] arr = {7, 2, 9, 4, 1};
        Metrics m = new Metrics();
        int kth = DeterministicSelect.select(arr, 2, m);
        Arrays.sort(arr);
        assertEquals(arr[2], kth);
    }

    @Test
    void testAllPositions() {
        int[] arr = {10, 3, 5, 8, 2, 7};
        int[] sorted = Arrays.copyOf(arr, arr.length);
        Arrays.sort(sorted);

        for (int k = 0; k < arr.length; k++) {
            Metrics m = new Metrics();
            int kth = DeterministicSelect.select(Arrays.copyOf(arr, arr.length), k, m);
            assertEquals(sorted[k], kth);
        }
    }

    @Test
    void testLargeRandom() {
        Random rand = new Random(123);
        int[] arr = rand.ints(1000, -1000, 1000).toArray();
        int[] sorted = Arrays.copyOf(arr, arr.length);
        Arrays.sort(sorted);

        for (int k = 0; k < 20; k++) {
            int index = rand.nextInt(arr.length);
            Metrics m = new Metrics();
            int kth = DeterministicSelect.select(Arrays.copyOf(arr, arr.length), index, m);
            assertEquals(sorted[index], kth);
        }
    }
}
