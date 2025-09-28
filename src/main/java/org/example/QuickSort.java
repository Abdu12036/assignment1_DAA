package org.example;

import java.util.Random;

public class QuickSort {

    private static final int CUTOFF = 16;
    private static final Random RAND = new Random();

    public static void sort(int[] arr) {
        Metrics dummy = new Metrics();
        sort(arr, dummy);
    }

    public static void sort(int[] arr, Metrics metrics) {
        sort(arr, 0, arr.length - 1, metrics);
    }

    private static void sort(int[] arr, int left, int right, Metrics metrics) {
        metrics.enterRecursion();

        if (right - left < 10) {
            insertionSort(arr, left, right);
            return;
        }

        if (right - left + 1 <= CUTOFF) {
            insertionSort(arr, left, right, metrics);
            metrics.exitRecursion();
            return;
        }

        int pivotIndex = left + RAND.nextInt(right - left + 1);
        int pivot = arr[pivotIndex];
        swap(arr, pivotIndex, right);

        int partitionIndex = partition(arr, left, right, pivot, metrics);

        if (partitionIndex - left < right - partitionIndex) {
            sort(arr, left, partitionIndex - 1, metrics);
            sort(arr, partitionIndex + 1, right, metrics);
        } else {
            sort(arr, partitionIndex + 1, right, metrics);
            sort(arr, left, partitionIndex - 1, metrics);
        }

        metrics.exitRecursion();
    }

    private static int partition(int[] arr, int left, int right, int pivot, Metrics metrics) {
        int i = left;
        int j = right - 1;

        while (i <= j) {
            while (i <= j) {
                metrics.incComparisons();
                if (arr[i] < pivot) i++;
                else break;
            }
            while (i <= j) {
                metrics.incComparisons();
                if (arr[j] >= pivot) j--;
                else break;
            }
            if (i <= j) {
                swap(arr, i, j);
                i++;
                j--;
            }
        }

        swap(arr, i, right);
        return i;
    }

    private static void insertionSort(int[] arr, int left, int right) {
        for (int i = left + 1; i <= right; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= left && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }


    private static void insertionSort(int[] arr, int left, int right, Metrics metrics) {
        for (int i = left + 1; i <= right; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= left) {
                metrics.incComparisons();
                if (arr[j] > key) {
                    arr[j + 1] = arr[j];
                    j--;
                } else break;
            }
            arr[j + 1] = key;
        }
    }

    private static void swap(int[] arr, int i, int j) {
        int tmp = arr[i];
        arr[i] = arr[j];
        arr[j] = tmp;
    }
}
