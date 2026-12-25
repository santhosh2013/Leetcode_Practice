package Problems;

public class FindtheDuplicateNumber {

    public static void main(String[] args) {
        System.out.println("Test 1: " + findDuplicate(new int[]{1,3,4,2,2}));
        System.out.println("Test 2: " + findDuplicate(new int[]{3,1,3,4,2}));
        System.out.println("Test 3: " + findDuplicate(new int[]{3,3,3,3,3}));
        System.out.println("Test 4: " + findDuplicate(new int[]{1,1}));
    }

    public static int findDuplicate(int[] nums) {
        int slow = nums[0], fast = nums[0];
        do {
            slow = nums[slow];
            fast = nums[nums[fast]];
        } while (slow != fast);

        slow = nums[0];
        while (slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }
        return slow;
    }
}

   //287
  //T.C:O(n)
 //S.C:O(1)
//Floyd's Cycle Detection approach