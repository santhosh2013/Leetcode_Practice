package SlidingWindow;

import java.util.*;

public class LongestSubstringWithoutRepeatingCharacters {

    public static void main(String[] args) {
        String s = "abcabcbb";

        int result = lengthOfLongestSubstring(s);
        System.out.println(result);
    }

    public static int lengthOfLongestSubstring(String s) {
        Set<Character> arr=new HashSet<>();
        int l=0;
        int m=0;
        for(int r=0;r<s.length();r++)
        {
            char c=s.charAt(r);
            while(arr.contains(c))
            {
                arr.remove(s.charAt(l));
                l++;
            }
            arr.add(c);
            m=Math.max(m,r-l+1);
        }
        return m;
    }
}

   //3
  //T.C:O(n)
 //S.C:O(min(n,m))
//Sliding Window + HashSet approach
