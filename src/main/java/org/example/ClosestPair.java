package org.example;

import java.util.*;

public class ClosestPair {

    public static double closestPair(Point[] points, Metrics metrics) {
        Point[] pointsByX = Arrays.copyOf(points, points.length);
        Arrays.sort(pointsByX, Comparator.comparingDouble(p -> p.x));

        Point[] pointsByY = Arrays.copyOf(points, points.length);
        Arrays.sort(pointsByY, Comparator.comparingDouble(p -> p.y));

        return closestPairRec(pointsByX, pointsByY, 0, points.length - 1, metrics);
    }

    private static double closestPairRec(Point[] px, Point[] py, int left, int right, Metrics metrics) {
        metrics.enterRecursion();

        if (right - left <= 3) {
            double d = bruteForce(px, left, right, metrics);
            metrics.exitRecursion();
            return d;
        }

        int mid = (left + right) / 2;
        double midX = px[mid].x;

        Point[] pyl = Arrays.stream(py).filter(p -> p.x <= midX).toArray(Point[]::new);
        Point[] pyr = Arrays.stream(py).filter(p -> p.x > midX).toArray(Point[]::new);

        double dl = closestPairRec(px, pyl, left, mid, metrics);
        double dr = closestPairRec(px, pyr, mid + 1, right, metrics);
        double d = Math.min(dl, dr);

        List<Point> strip = new ArrayList<>();
        for (Point p : py) {
            if (Math.abs(p.x - midX) < d) strip.add(p);
        }

        double dStrip = stripClosest(strip, d, metrics);

        metrics.exitRecursion();
        return Math.min(d, dStrip);
    }

    private static double bruteForce(Point[] points, int left, int right, Metrics metrics) {
        double min = Double.POSITIVE_INFINITY;
        for (int i = left; i <= right; i++) {
            for (int j = i + 1; j <= right; j++) {
                metrics.incComparisons();
                min = Math.min(min, dist(points[i], points[j]));
            }
        }
        return min;
    }

    private static double stripClosest(List<Point> strip, double d, Metrics metrics) {
        double min = d;
        for (int i = 0; i < strip.size(); i++) {
            for (int j = i + 1; j < strip.size() && j <= i + 7; j++) {
                metrics.incComparisons();
                min = Math.min(min, dist(strip.get(i), strip.get(j)));
            }
        }
        return min;
    }

    private static double dist(Point a, Point b) {
        double dx = a.x - b.x;
        double dy = a.y - b.y;
        return Math.sqrt(dx * dx + dy * dy);
    }
}
