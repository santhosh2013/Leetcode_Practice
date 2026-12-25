package DailyQuestions;

public class SumGame {

    static class Solution {
        public boolean sumGame(String num) {
            int n = num.length();
            int s1 = 0, s2 = 0, q1 = 0, q2 = 0;
            for (int i = 0; i < n / 2; i++) {
                char ch = num.charAt(i);
                if (ch == '?') q1++; else s1 += ch - '0';
            }
            for (int i = n / 2; i < n; i++) {
                char ch = num.charAt(i);
                if (ch == '?') q2++; else s2 += ch - '0';
            }
            int d1 = q1 - q2, d2 = s2 - s1;
            boolean bobWins = (d1 % 2 == 0) && (d2 == 9 * d1 / 2);
            return !bobWins;
        }
    }

    static void run(String num, boolean expected) {
        boolean got = new Solution().sumGame(num);
        System.out.printf("%-16s -> %-6s (expected %-6s) %s%n",
                num, got, expected, got == expected ? "✓" : "✗ MISMATCH");
    }

    public static void main(String[] args) {
        run("5023",      false);   // LC sample 1 — already equal, no '?'
        run("25??",      true);    // LC sample 2 — gap 7 != 9
        run("?3295???",  false);   // LC sample 3 — gap exactly 9
        run("??",        false);   // one each side, gap 0 -> Bob mirrors
        run("?0",        true);    // odd '?' count -> Alice
        run("0?",        true);    // odd '?' count -> Alice
        run("00",        false);   // equal, no moves
        run("01",        true);    // unequal, no '?' -> Alice already won
        run("????",      false);   // symmetric, Bob mirrors every move
        run("9??0",      true);    // q1=1,q2=1 -> d1=0, need d2==0, but d2=-9
        run("18??",      false);   // s1=9, gap 9 == 9*2/2 -> Bob
        run("??18",      false);   // mirrored, gap -9 == 9*(2)/2 flipped -> Bob
    }
}

    // Daily Question: 2 (23/08/2026)
   // 1927
  // T.C:O(n)
 // S.C:O(1)
// Greedy / Game-Theoretic Invariant (Parity + 9-Compensation) approach