package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.Random;

class QuickSortTest {

    @Test
    void testEmptyArray() {
        int[] arr = {};
        QuickSort.sort(arr.clone());
        assertArrayEquals(new int[]{}, arr);
    }

    @Test
    void testDuplicates() {
        int[] arr = {5, 5, 5, 5};
        QuickSort.sort(arr);
        assertArrayEquals(new int[]{5, 5, 5, 5}, arr);
    }


    @Test
    void testSmallArray() {
        int[] arr = {9, 4, 7, 3, 1, 5};
        Metrics m = new Metrics();
        QuickSort.sort(arr, m);
        assertArrayEquals(new int[]{1, 3, 4, 5, 7, 9}, arr);
    }

    @Test
    void testAlreadySorted() {
        int[] arr = {1, 2, 3, 4, 5};
        Metrics m = new Metrics();
        QuickSort.sort(arr, m);
        assertArrayEquals(new int[]{1, 2, 3, 4, 5}, arr);
    }

    @Test
    void testRandomLargeArray() {
        Random rand = new Random(123);
        int[] arr = rand.ints(1000, -1000, 1000).toArray();
        int[] copy = Arrays.copyOf(arr, arr.length);
        Arrays.sort(copy);

        Metrics m = new Metrics();
        QuickSort.sort(arr, m);
        assertArrayEquals(copy, arr);
    }
}
