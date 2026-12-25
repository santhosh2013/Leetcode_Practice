package Problems;

import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

public class MinimumCoins {

    static void findMin(int V) {
        Vector<Integer> ans = new Vector<>();
        int deno[] = {1, 2, 5, 10, 20, 50, 100, 500, 1000};
        int n = deno.length;
        for (int i = n - 1; i >= 0; i--) {
            while (V >= deno[i]) {
                V -= deno[i];
                ans.add(deno[i]);
            }
        }
        for (int i = 0; i < ans.size(); i++) {
            System.out.print(" " + ans.elementAt(i));
        }
    }

    // modern equivalent, returns the list instead of printing
    static List<Integer> minCoins(int V) {
        int[] deno = {1, 2, 5, 10, 20, 50, 100, 500, 1000};
        List<Integer> ans = new ArrayList<>();
        for (int i = deno.length - 1; i >= 0; i--)
            while (V >= deno[i]) { V -= deno[i]; ans.add(deno[i]); }
        return ans;
    }

    public static void main(String[] args) {
        int[] tests = {93, 43, 121, 1000, 1, 2, 4, 7, 3253, 0};

        for (int v : tests) {
            System.out.printf("V=%-6d ->", v);
            findMin(v);
            System.out.printf("   (%d coins)%n", minCoins(v).size());
        }
    }
}


  // T.C: O(m+k)
 // S.C: O(k)
// Greedy (Largest-Denomination-First) Coin Change approach