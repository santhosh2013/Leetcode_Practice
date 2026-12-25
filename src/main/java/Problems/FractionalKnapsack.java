package Problems;

import java.util.Arrays;
import java.util.Comparator;

public class FractionalKnapsack {

    static class Item {
        int value, weight;
        Item(int value, int weight) { this.value = value; this.weight = weight; }
        @Override public String toString() { return "(v=" + value + ",w=" + weight + ")"; }
    }

    static class itemComparator implements Comparator<Item> {
        @Override
        public int compare(Item a, Item b) {
            double r1 = (double) (a.value) / (double) (a.weight);
            double r2 = (double) (b.value) / (double) (b.weight);
            if (r1 < r2) return 1;
            else if (r1 > r2) return -1;
            else return 0;
        }
    }

    static class solve {
        double fractionalKnapsack(int W, Item arr[], int n) {
            Arrays.sort(arr, new itemComparator());
            int curWeight = 0;
            double finalvalue = 0.0;
            for (int i = 0; i < n; i++) {
                if (curWeight + arr[i].weight <= W) {
                    curWeight += arr[i].weight;
                    finalvalue += arr[i].value;
                } else {
                    int remain = W - curWeight;
                    finalvalue += ((double) arr[i].value / (double) arr[i].weight) * (double) remain;
                    break;
                }
            }
            return finalvalue;
        }
    }

    public static void main(String[] args) {
        solve sol = new solve();

        // Test 1 — classic example
        Item[] t1 = { new Item(60, 10), new Item(100, 20), new Item(120, 30) };
        System.out.printf("W=50  %-45s -> %.2f%n", Arrays.toString(t1),
                sol.fractionalKnapsack(50, t1, t1.length));   // 240.00

        // Test 2 — everything fits
        Item[] t2 = { new Item(60, 10), new Item(100, 20) };
        System.out.printf("W=50  %-45s -> %.2f%n", Arrays.toString(t2),
                sol.fractionalKnapsack(50, t2, t2.length));   // 160.00

        // Test 3 — single item, partial
        Item[] t3 = { new Item(100, 20) };
        System.out.printf("W=10  %-45s -> %.2f%n", Arrays.toString(t3),
                sol.fractionalKnapsack(10, t3, t3.length));   // 50.00

        // Test 4 — unsorted input, proves the comparator works
        Item[] t4 = { new Item(120, 30), new Item(60, 10), new Item(100, 20) };
        System.out.printf("W=50  %-45s -> %.2f%n", Arrays.toString(t4),
                sol.fractionalKnapsack(50, t4, t4.length));   // 240.00

        // Test 5 — equal ratios (comparator returns 0)
        Item[] t5 = { new Item(10, 5), new Item(20, 10), new Item(40, 20) };
        System.out.printf("W=15  %-45s -> %.2f%n", Arrays.toString(t5),
                sol.fractionalKnapsack(15, t5, t5.length));   // 30.00

        // Test 6 — W = 0
        Item[] t6 = { new Item(60, 10) };
        System.out.printf("W=0   %-45s -> %.2f%n", Arrays.toString(t6),
                sol.fractionalKnapsack(0, t6, t6.length));    // 0.00
    }
}

  //T.C:O(n log n)
 //S.C:O(log n)
//Greedy by Value/Weight Ratio (Sort Descending, then Fill) approach