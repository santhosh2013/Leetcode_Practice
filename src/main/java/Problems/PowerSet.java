package Problems;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PowerSet {

    static class Solution {
        public List<String> AllPossibleStrings(String s) {
            int n = s.length();
            List<String> ans = new ArrayList<>();
            for (int num = 1; num < (1 << n); num++) {
                StringBuilder sub = new StringBuilder();
                for (int i = 0; i < n; i++)
                    if ((num & (1 << i)) != 0) sub.append(s.charAt(i));
                ans.add(sub.toString());
            }
            Collections.sort(ans);
            return ans;
        }

        // recursive variant, for cross-checking
        public List<String> recursive(String s) {
            List<String> ans = new ArrayList<>();
            solve(0, s, new StringBuilder(), ans);
            Collections.sort(ans);
            return ans;
        }

        private void solve(int ind, String s, StringBuilder cur, List<String> ans) {
            if (ind == s.length()) {
                if (cur.length() > 0) ans.add(cur.toString());
                return;
            }
            cur.append(s.charAt(ind));
            solve(ind + 1, s, cur, ans);
            cur.deleteCharAt(cur.length() - 1);
            solve(ind + 1, s, cur, ans);
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        String[] tests = { "abc", "abcd", "a", "", "aab", "xy" };

        for (String t : tests) {
            List<String> bits = sol.AllPossibleStrings(t);
            List<String> rec  = sol.recursive(t);
            int expected = (1 << t.length()) - 1;
            System.out.printf("\"%s\" (n=%d)%n", t, t.length());
            System.out.printf("   -> %s%n", bits);
            System.out.printf("   count=%d  expected 2^%d-1=%d  matchesRecursive=%b%n",
                    bits.size(), t.length(), expected, bits.equals(rec));
        }
    }
}

  //T.C: O(2^n x n)
 //S.C: (2^n x n)
//Bitmask Enumeration of Power Set (Iterative Subset Generation) approach