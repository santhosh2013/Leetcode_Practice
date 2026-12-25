package ArraysandHashing;

import java.util.HashMap;
import java.util.Map;

public class TwoSum {

    public static void main(String[] args) {
        int[] nums = {2, 7, 11, 15};
        int target = 9;

        int[] result = twoSum(nums, target);

        System.out.println("[" + result[0] + ", " + result[1] + "]");
    }

    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> arr = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int a = target - nums[i];
            if (arr.containsKey(a)) {
                return new int[]{arr.get(a), i};
            }
            arr.put(nums[i], i);
        }
        return new int[]{};
    }
}
   //1
  //S.C:O(n)
 //T.C:O(n)
//One-Pass HashMap approach