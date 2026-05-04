package ex2;
import java.util.Scanner;

public class ClosestPairMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] points = new int[n][2];

        for (int i = 0; i < n; i++) {
            points[i][0] = sc.nextInt();
            points[i][1] = sc.nextInt();
        }

        ClosestPair cp = new ClosestPair();
        double result = cp.findClosest(points);

        System.out.println(result);
    }
}
class ClosestPair {
    public double findClosest(int[][] points) {
        int n = points.length;
        double minDist = Double.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                double dx = points[i][0] - points[j][0];
                double dy = points[i][1] - points[j][1];
                double dist = Math.sqrt(dx * dx + dy * dy);
                if (dist < minDist) {
                    minDist = dist;
                }
            }
        }
        return minDist;
    }
}