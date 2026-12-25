package Problems;

public class PalindromeLinkedList {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }
    //Main
    static class Solution {
        public boolean isPalindrome(ListNode head) {
            if (head == null || head.next == null) return true;
            ListNode slow = head;
            ListNode fast = head;
            while (fast.next != null && fast.next.next != null) {
                slow = slow.next;
                fast = fast.next.next;
            }
            slow.next = reverseList(slow.next);
            slow = slow.next;
            while (slow != null) {
                if (head.val != slow.val) return false;
                head = head.next;
                slow = slow.next;
            }
            return true;
        }

        ListNode reverseList(ListNode head) {
            ListNode pre = null, next = null;
            while (head != null) {
                next = head.next;
                head.next = pre;
                pre = head;
                head = next;
            }
            return pre;
        }
    }

    static ListNode build(int... vals) {
        ListNode dummy = new ListNode(0), tail = dummy;
        for (int v : vals) { tail.next = new ListNode(v); tail = tail.next; }
        return dummy.next;
    }

    static String toStr(ListNode h) {
        StringBuilder sb = new StringBuilder("[");
        while (h != null) { sb.append(h.val); if (h.next != null) sb.append(" -> "); h = h.next; }
        return sb.append("]").toString();
    }

    public static void main(String[] args) {
        Solution sol = new Solution();

        int[][] tests = {
                {1, 2, 2, 1},
                {1, 2, 3, 2, 1},
                {1, 2},
                {1},
                {1, 1},
                {1, 2, 3},
                {1, 0, 1},
                {}
        };

        for (int[] t : tests) {
            ListNode head = build(t);
            String before = toStr(head);
            System.out.printf("%-25s -> %b%n", before, sol.isPalindrome(head));
        }
    }
}

   //234
  //T.C:O(n)
 //S.C:O(1)
//Slow-Fast Pointer + In-Place Reversal of Second Half (Two-Pointer Compare) approach