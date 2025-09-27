package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Random;

class ClosestPairTest {

    private static double naiveClosest(Point[] points) {
        double min = Double.POSITIVE_INFINITY;
        for (int i = 0; i < points.length; i++) {
            for (int j = i + 1; j < points.length; j++) {
                double dx = points[i].x - points[j].x;
                double dy = points[i].y - points[j].y;
                min = Math.min(min, Math.sqrt(dx * dx + dy * dy));
            }
        }
        return min;
    }

    @Test
    void testSmallFixed() {
        Point[] points = {
                new Point(0,0),
                new Point(3,4),
                new Point(5,1),
                new Point(1,1)
        };
        Metrics m = new Metrics();
        double d = ClosestPair.closestPair(points, m);
        assertEquals(Math.sqrt(2), d, 1e-9);
    }

    @Test
    void testRandomSmall() {
        Random rand = new Random(42);
        for (int n = 2; n <= 200; n += 20) {
            Point[] points = new Point[n];
            for (int i = 0; i < n; i++) {
                points[i] = new Point(rand.nextDouble()*1000, rand.nextDouble()*1000);
            }
            Metrics m = new Metrics();
            double d1 = ClosestPair.closestPair(points, m);
            double d2 = naiveClosest(points);
            assertEquals(d2, d1, 1e-6);
        }
    }

    @Test
    void testLargeRandom() {
        Random rand = new Random(123);
        Point[] points = new Point[10000];
        for (int i = 0; i < points.length; i++) {
            points[i] = new Point(rand.nextDouble()*10000, rand.nextDouble()*10000);
        }
        Metrics m = new Metrics();
        double d = ClosestPair.closestPair(points, m);
        assertTrue(d >= 0);
    }
}
