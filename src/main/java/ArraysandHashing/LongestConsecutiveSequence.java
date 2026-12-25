package ArraysandHashing;

import java.util.*;

public class LongestConsecutiveSequence {

    public static void main(String[] args) {
        int[] nums = {100, 4, 200, 1, 3, 2};

        int result = longestConsecutive(nums);

        System.out.println(result);
    }

    public static int longestConsecutive(int[] nums) {
        int n=nums.length;
        if(n==0) return 0;
        Set<Integer> m=new HashSet<>();
        for(int i:nums)
        {
            m.add(i);
        }
        int longest=1;
        for(int i:m)
        {
            if(!m.contains(i-1))
            {
                int curr=i;
                int currstreak=1;
                while(m.contains(curr+1))
                {
                    curr++;
                    currstreak++;
                }
                longest=Math.max(longest,currstreak);
            }
        }
        return longest;
    }
}

   //128
  //T.C:O(n)
 //S.C:O(n)
//HashSet (count only from sequence starts) approach