package org.example;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.Random;

public class CliRunner {

    public static void main(String[] args) throws IOException {
        if (args.length < 3) {
            System.out.println("Usage: java -jar app.jar <algo> <n> <trials>");
            System.out.println("Algo options: mergesort, quicksort, select, closest");
            return;
        }

        String algo = args[0].toLowerCase();
        int n = Integer.parseInt(args[1]);
        int trials = Integer.parseInt(args[2]);

        FileWriter writer = new FileWriter("results.csv", true);
        writer.write("algo,n,time,comparisons,maxDepth\n");

        for (int t = 0; t < trials; t++) {
            Metrics metrics = new Metrics();
            long start = System.nanoTime();

            switch (algo) {
                case "mergesort" -> {
                    int[] arr = randomArray(n);
                    MergeSort.sort(arr, metrics);
                }
                case "quicksort" -> {
                    int[] arr = randomArray(n);
                    QuickSort.sort(arr, metrics);
                }
                case "select" -> {
                    int[] arr = randomArray(n);
                    int k = new Random().nextInt(n);
                    DeterministicSelect.select(arr, k, metrics);
                }
                case "closest" -> {
                    Point[] points = randomPoints(n);
                    ClosestPair.closestPair(points, metrics);
                }
                default -> {
                    System.out.println("Unknown algorithm: " + algo);
                    writer.close();
                    return;
                }
            }

            long end = System.nanoTime();
            long timeMs = (end - start) / 1_000_000;

            writer.write(String.format("%s,%d,%d,%d,%d\n",
                    algo, n, timeMs, metrics.getComparisons(), metrics.getMaxDepth()));
        }

        writer.close();
        System.out.println("Results written to results.csv");
    }

    private static int[] randomArray(int n) {
        Random rand = new Random();
        return rand.ints(n, -100000, 100000).toArray();
    }

    private static Point[] randomPoints(int n) {
        Random rand = new Random();
        Point[] pts = new Point[n];
        for (int i = 0; i < n; i++) {
            pts[i] = new Point(rand.nextDouble() * 10000, rand.nextDouble() * 10000);
        }
        return pts;
    }
}
