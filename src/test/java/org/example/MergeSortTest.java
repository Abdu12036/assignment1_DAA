package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.Random;

class MergeSortTest {

    @Test
    void testDuplicates() {
        int[] arr = {4, 4, 4, 4, 4};
        Metrics m = new Metrics();
        MergeSort.sort(arr, m);
        assertArrayEquals(new int[]{4, 4, 4, 4, 4}, arr);
    }

    @Test
    void testTinyArray() {
        int[] arr = {3, 1};
        MergeSort.sort(arr);
        assertArrayEquals(new int[]{1, 3}, arr);
    }


    @Test
    void testSmallArray() {
        int[] arr = {5, 2, 9, 1, 5, 6};
        Metrics m = new Metrics();
        MergeSort.sort(arr, m);
        assertArrayEquals(new int[]{1, 2, 5, 5, 6, 9}, arr);
    }

    @Test
    void testAlreadySorted() {
        int[] arr = {1, 2, 3, 4, 5};
        Metrics m = new Metrics();
        MergeSort.sort(arr, m);
        assertArrayEquals(new int[]{1, 2, 3, 4, 5}, arr);
    }

    @Test
    void testRandomLargeArray() {
        Random rand = new Random(42);
        int[] arr = rand.ints(1000, -1000, 1000).toArray();
        int[] copy = Arrays.copyOf(arr, arr.length);
        Arrays.sort(copy);

        Metrics m = new Metrics();
        MergeSort.sort(arr, m);
        assertArrayEquals(copy, arr);
    }
}
