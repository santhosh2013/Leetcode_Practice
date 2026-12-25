package TwoPointers;

import java.util.Arrays;

public class TwoSumIIInputArrayIsSorted {

    public static void main(String[] args) {
        int[] numbers = {2, 7, 11, 15};
        int target = 9;

        int[] result = twoSum(numbers, target);

        System.out.println(Arrays.toString(result));
    }

    public static int[] twoSum(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;

        while (left < right) {
            int sum = numbers[left] + numbers[right];

            if (sum == target) {
                return new int[] {left + 1, right + 1};
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }

        return new int[] {-1, -1};
    }
}

   //167
  //T.C:O(n)
 //S.C:O(1)
//Two Pointers (move based on sum vs target) approach

//Same code of TwoSum change is: return new int[]{arr.get(a)+1, i+1};
//but S.C will be O(n) in this case and approach will be different