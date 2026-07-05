package BinarySearch;

public class BinarySearch {

    public static void main(String[] args) {
        int[] nums = {-1, 0, 3, 5, 9, 12};

        System.out.println(search(nums, 9));
        System.out.println(search(nums, 2));
        System.out.println(search(nums, -1));
        System.out.println(search(nums, 12));
    }

    public static int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1;
    }
}

   //704
  //T.C:O(log n)
 //S.C:O(1)
//Classic Binary Search (left/right/mid) approach