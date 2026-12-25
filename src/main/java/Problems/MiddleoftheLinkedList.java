package Problems;

public class MiddleoftheLinkedList {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }
    //Main
    static class Solution {
        public ListNode middleNode(ListNode head) {
            ListNode slow = head, fast = head;
            while (fast != null && fast.next != null) {
                slow = slow.next;
                fast = fast.next.next;
            }
            return slow;
        }
    }

    // ---------- helpers ----------
    static ListNode build(int... vals) {
        ListNode dummy = new ListNode(0), tail = dummy;
        for (int v : vals) { tail.next = new ListNode(v); tail = tail.next; }
        return dummy.next;
    }

    static String toStr(ListNode head) {
        StringBuilder sb = new StringBuilder("[");
        while (head != null) {
            sb.append(head.val);
            if (head.next != null) sb.append(" -> ");
            head = head.next;
        }
        return sb.append("]").toString();
    }

    public static void main(String[] args) {
        Solution sol = new Solution();

        int[][] tests = {
                {1, 2, 3, 4, 5},
                {1, 2, 3, 4, 5, 6},
                {1},
                {1, 2},
                {1, 2, 3},
                {}
        };

        for (int[] t : tests) {
            ListNode head = build(t);
            System.out.printf("%-25s -> %s%n",
                    toStr(head), toStr(sol.middleNode(head)));
        }
    }
}

   //876
  //T.C:O(n)
 //S.C:O(1)
//Two-Pointer / Slow-Fast Pointer (Floyd's Tortoise & Hare) approach