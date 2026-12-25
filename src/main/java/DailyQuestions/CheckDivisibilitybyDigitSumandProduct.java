package DailyQuestions;

public class CheckDivisibilitybyDigitSumandProduct {

    static class Solution {
        public boolean checkDivisibility(int n) {
            int sum = 0, prod = 1;
            for (int x = n; x > 0; x /= 10) {
                int d = x % 10;
                sum  += d;
                prod *= d;
            }
            return n % (sum + prod) == 0;
        }
    }

    // string-based oracle
    static boolean brute(int n) {
        int sum = 0;
        long prod = 1;
        for (char c : String.valueOf(n).toCharArray()) {
            sum  += c - '0';
            prod *= c - '0';
        }
        return n % (sum + prod) == 0;
    }

    static void run(int n, String note) {
        boolean got = new Solution().checkDivisibility(n), exp = brute(n);
        System.out.printf("n=%-12d -> %-6s (expected %-6s) %-6s  %s%n",
                n, got, exp, got == exp ? "✓" : "✗", note);
    }

    public static void main(String[] args) {
        run(99,         "LC sample: sum=18 prod=81 -> 99 | 99");
        run(23,         "LC sample: sum=5 prod=6 -> 11, no");
        run(1,          "single digit: sum=1 prod=1 -> 2, 1%2=1");
        run(2,          "single digit: sum=2 prod=2 -> 4, no");
        run(9,          "single digit: sum=9 prod=9 -> 18, no");
        run(105,        "contains 0 -> prod=0, NO CRASH");
        run(10,         "sum=1 prod=0 -> divisor 1, always true");
        run(1000000000, "max constraint, prod=0 -> divisor 1");
        run(999999999,  "worst-case product 9^9 = 387420489");
        run(11,         "sum=2 prod=1 -> 3, no");
        run(12,         "sum=3 prod=2 -> 5, no");
        run(36,         "sum=9 prod=18 -> 27, no");

        // exhaustive check vs oracle
        boolean ok = true;
        for (int i = 1; i <= 2_000_000; i++)
            if (new Solution().checkDivisibility(i) != brute(i)) { ok = false; break; }
        System.out.println("\nexhaustive 1..2,000,000: " + (ok ? "ALL PASS ✓" : "FAILED ✗"));

        // how many are divisible?
        int count = 0;
        for (int i = 1; i <= 1000; i++) if (new Solution().checkDivisibility(i)) count++;
        System.out.println("divisible in 1..1000: " + count);
    }
}

    // Daily Question: 1 (22/08/2026)
   // 3622
  // T.C:O(log 10 n)
 // S.C:O(1)
// Single-Pass Digit Extraction (Modulo/Divide Loop) approach