package org.example;

import java.util.Arrays;

public class DeterministicSelect {

    public static int select(int[] arr, int k, Metrics metrics) {
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("Array is empty");
        }
        if (k < 0 || k >= arr.length) {
            throw new IllegalArgumentException("k out of bounds");
        }

        if (arr.length <= 5) {
            metrics.incAllocations();
            int[] copy = arr.clone();
            Arrays.sort(copy);
            return copy[k];
        }

        return select(arr, 0, arr.length - 1, k, metrics);
    }

    public static int select(int[] arr, int k) {
        return select(arr, k, new Metrics());
    }

    private static int select(int[] arr, int left, int right, int k, Metrics metrics) {
        metrics.enterRecursion();

        if (left == right) {
            metrics.exitRecursion();
            return arr[left];
        }

        int pivotIndex = medianOfMedians(arr, left, right, metrics);
        int pivotFinal = partition(arr, left, right, pivotIndex, metrics);

        if (k == pivotFinal) {
            metrics.exitRecursion();
            return arr[k];
        } else if (k < pivotFinal) {
            int result = select(arr, left, pivotFinal - 1, k, metrics);
            metrics.exitRecursion();
            return result;
        } else {
            int result = select(arr, pivotFinal + 1, right, k, metrics);
            metrics.exitRecursion();
            return result;
        }
    }

    private static int partition(int[] arr, int left, int right, int pivotIndex, Metrics metrics) {
        int pivotValue = arr[pivotIndex];
        swap(arr, pivotIndex, right);
        int storeIndex = left;

        for (int i = left; i < right; i++) {
            metrics.incComparisons();
            if (arr[i] < pivotValue) {
                swap(arr, storeIndex, i);
                storeIndex++;
            }
        }
        swap(arr, right, storeIndex);
        return storeIndex;
    }

    private static int medianOfMedians(int[] arr, int left, int right, Metrics metrics) {
        int n = right - left + 1;
        if (n <= 5) {
            Arrays.sort(arr, left, right + 1);
            return left + n / 2;
        }

        int numMedians = 0;
        for (int i = left; i <= right; i += 5) {
            int subRight = Math.min(i + 4, right);
            Arrays.sort(arr, i, subRight + 1);
            int median = i + (subRight - i) / 2;
            swap(arr, left + numMedians, median);
            numMedians++;
        }

        return medianOfMedians(arr, left, left + numMedians - 1, metrics);
    }

    private static void swap(int[] arr, int i, int j) {
        int tmp = arr[i];
        arr[i] = arr[j];
        arr[j] = tmp;
    }
}
