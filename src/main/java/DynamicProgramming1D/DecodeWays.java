package DynamicProgramming1D;

public class DecodeWays {

    public static void main(String[] args) {
        System.out.println("Test 1: " + numDecodings("12"));
        System.out.println("Test 2: " + numDecodings("226"));
        System.out.println("Test 3: " + numDecodings("06"));
        System.out.println("Test 4: " + numDecodings("10"));
        System.out.println("Test 5: " + numDecodings("2101"));
    }

    public static int numDecodings(String s) {
        if (s.isEmpty() || s.charAt(0) == '0') return 0;

        int n = s.length();
        int twoBefore = 1;
        int oneBefore = 1;

        for (int i = 2; i <= n; i++) {
            int current = 0;

            if (s.charAt(i - 1) != '0') {
                current += oneBefore;
            }

            int twoDigit = Integer.parseInt(s.substring(i - 2, i));
            if (twoDigit >= 10 && twoDigit <= 26) {
                current += twoBefore;
            }

            twoBefore = oneBefore;
            oneBefore = current;
        }

        return oneBefore;
    }
}

   //91
  //T.C:O(n)
 //S.C:O(1)
//Bottom-Up DP with Rolling Variables approach