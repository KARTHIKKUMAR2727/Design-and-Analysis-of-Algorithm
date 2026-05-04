package ex9;
import java.util.Scanner;
import java.util.PriorityQueue;

public class KnapsackMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] values = new int[n];
        int[] weights = new int[n];

        for (int i = 0; i < n; i++) {
            values[i] = sc.nextInt();
            weights[i] = sc.nextInt();
        }

        int W = sc.nextInt();

        KnapsackBB knapsack = new KnapsackBB(values, weights, W);
        int result = knapsack.solve();

        System.out.println(result);
    }
}
class Node {
    int level;
    int profit;
    int weight;
    double bound;
}

class Item {
    int value;
    int weight;
    double ratio;

    Item(int v, int w) {
        value = v;
        weight = w;
        ratio = (double) v / w;
    }
}

class KnapsackBB {
    private int n;
    private int W;
    private Item[] items;

    public KnapsackBB(int[] values, int[] weights, int W) {
        this.n = values.length;
        this.W = W;
        items = new Item[n];
        for (int i = 0; i < n; i++) {
            items[i] = new Item(values[i], weights[i]);
        }

        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (items[i].ratio < items[j].ratio) {
                    Item temp = items[i];
                    items[i] = items[j];
                    items[j] = temp;
                }
            }
        }
    }

    private double bound(Node u) {
        if (u.weight >= W) return 0;

        double profitBound = u.profit;
        int j = u.level + 1;
        int totalWeight = u.weight;

        while (j < n && totalWeight + items[j].weight <= W) {
            totalWeight += items[j].weight;
            profitBound += items[j].value;
            j++;
        }

        if (j < n) {
            profitBound += (W - totalWeight) * items[j].ratio;
        }

        return profitBound;
    }

    public int solve() {
        PriorityQueue<Node> pq = new PriorityQueue<>((a, b) -> Double.compare(b.bound, a.bound));

        Node u = new Node();
        Node v = new Node();

        u.level = -1;
        u.profit = 0;
        u.weight = 0;
        u.bound = bound(u);

        pq.add(u);
        int maxProfit = 0;

        while (!pq.isEmpty()) {
            u = pq.poll();

            if (u.bound > maxProfit) {
                v = new Node();
                v.level = u.level + 1;

                v.weight = u.weight + items[v.level].weight;
                v.profit = u.profit + items[v.level].value;

                if (v.weight <= W && v.profit > maxProfit) {
                    maxProfit = v.profit;
                }

                v.bound = bound(v);
                if (v.bound > maxProfit) {
                    pq.add(v);
                }

                v = new Node();
                v.level = u.level + 1;
                v.weight = u.weight;
                v.profit = u.profit;

                v.bound = bound(v);
                if (v.bound > maxProfit) {
                    pq.add(v);
                }
            }
        }

        return maxProfit;
    }
}