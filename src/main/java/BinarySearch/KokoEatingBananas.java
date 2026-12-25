package BinarySearch;

public class KokoEatingBananas {

    public static void main(String[] args) {
        System.out.println(minEatingSpeed(new int[]{3, 6, 7, 11}, 8));
        System.out.println(minEatingSpeed(new int[]{30, 11, 23, 4, 20}, 5));
        System.out.println(minEatingSpeed(new int[]{30, 11, 23, 4, 20}, 6));
    }

    public static int minEatingSpeed(int[] piles, int h) {
        int left = 1;
        int right = 0;
        for (int pile : piles) {
            right = Math.max(right, pile);
        }

        int result = right;

        while (left <= right) {
            int speed = left + (right - left) / 2;

            if (canFinish(piles, h, speed)) {
                result = speed;
                right = speed - 1;
            } else {
                left = speed + 1;
            }
        }

        return result;
    }

    private static boolean canFinish(int[] piles, int h, int speed) {
        long hours = 0;
        for (int pile : piles) {
            hours += (pile + speed - 1) / speed;
        }
        return hours <= h;
    }
}

   //875
  //T.C:O(n log m)
 //S.C:O(1)
//Binary Search on Answer Space (eating speed) approach