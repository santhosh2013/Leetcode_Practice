package SlidingWindow;

public class PermutationinString {

    public static void main(String[] args) {
        String s1 = "ab";
        String s2 = "eidbaooo";

        boolean result = checkInclusion(s1, s2);

        System.out.println(result);
    }

    public static boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) return false;

        int[] s1Count = new int[26];
        int[] windowCount = new int[26];

        for (int i = 0; i < s1.length(); i++) {
            s1Count[s1.charAt(i) - 'a']++;
            windowCount[s2.charAt(i) - 'a']++;
        }

        if (matches(s1Count, windowCount)) return true;

        for (int right = s1.length(); right < s2.length(); right++) {
            windowCount[s2.charAt(right) - 'a']++;
            windowCount[s2.charAt(right - s1.length()) - 'a']--;

            if (matches(s1Count, windowCount)) return true;
        }

        return false;
    }

    private static boolean matches(int[] a, int[] b) {
        for (int i = 0; i < 26; i++) {
            if (a[i] != b[i]) return false;
        }
        return true;
    }
}

   //567
  //T.C:O(n)
 //S.C:O(1)
//Fixed-Size Sliding Window + Frequency Match approach