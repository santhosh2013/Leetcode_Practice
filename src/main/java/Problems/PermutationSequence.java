package Problems;

import java.util.*;

public class PermutationSequence {

    public static void main(String[] args) {
        System.out.println("Test 1 n=3, k=3  : " + getPermutation(3, 3));   // "213"
        System.out.println("Test 2 n=4, k=9  : " + getPermutation(4, 9));   // "2314"
        System.out.println("Test 3 n=3, k=1  : " + getPermutation(3, 1));   // "123"
        System.out.println("Test 4 n=1, k=1  : " + getPermutation(1, 1));   // "1"
        System.out.println("Test 5 n=3, k=6  : " + getPermutation(3, 6));   // "321"
        System.out.println("Test 6 n=4, k=1  : " + getPermutation(4, 1));   // "1234"
        System.out.println("Test 7 n=4, k=24 : " + getPermutation(4, 24));  // "4321"
        System.out.println("Test 8 n=9, k=362880 : " + getPermutation(9, 362880)); // "987654321"
        System.out.println("Test 9 n=9, k=1  : " + getPermutation(9, 1));   // "123456789"

        // brute-force cross-check for n = 1..5
        System.out.println("\nCross-check n=1..5 vs brute force:");
        for (int n = 1; n <= 5; n++) {
            List<String> all = bruteForce(n);
            boolean ok = true;
            for (int k = 1; k <= all.size(); k++)
                if (!all.get(k - 1).equals(getPermutation(n, k))) { ok = false; break; }
            System.out.println("  n=" + n + " (" + all.size() + " perms): " + (ok ? "PASS" : "FAIL"));
        }
    }

    static String getPermutation(int n, int k) {
        int fact = 1;
        List<Integer> numbers = new ArrayList<>();

        for (int i = 1; i < n; i++) {   // fact = (n-1)!, numbers = 1..n-1
            fact = fact * i;
            numbers.add(i);
        }
        numbers.add(n);                 // numbers = 1..n

        StringBuilder ans = new StringBuilder();
        k = k - 1;                      // 1-indexed → 0-indexed

        while (true) {
            int idx = k / fact;
            ans.append(numbers.get(idx));
            numbers.remove(idx);

            if (numbers.isEmpty()) break;   // also prevents /0 below

            k = k % fact;
            fact = fact / numbers.size();
        }
        return ans.toString();
    }

    /** brute force: all permutations in lexicographic order */
    static List<String> bruteForce(int n) {
        List<String> out = new ArrayList<>();
        boolean[] used = new boolean[n + 1];
        build(n, new StringBuilder(), used, out);
        return out;
    }

    static void build(int n, StringBuilder sb, boolean[] used, List<String> out) {
        if (sb.length() == n) { out.add(sb.toString()); return; }
        for (int d = 1; d <= n; d++) {
            if (used[d]) continue;
            used[d] = true;
            sb.append(d);
            build(n, sb, used, out);
            sb.deleteCharAt(sb.length() - 1);
            used[d] = false;
        }
    }
}

   //60
  //T.C: O(n²)
 //S.C: O(n)
//Factorial number system (Lehmer code) approach