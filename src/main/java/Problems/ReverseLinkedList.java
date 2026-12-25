package Problems;

public class ReverseLinkedList {

    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }
    //Main
    static class Solution {
        public ListNode reverseList(ListNode head) {
            ListNode newHead = null;
            while (head != null) {
                ListNode next = head.next;
                head.next = newHead;
                newHead = head;
                head = next;
            }
            return newHead;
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
                {1, 2},
                {1},
                {},
                {7, 7, 7},
                {-1, 0, 5}
        };

        for (int[] t : tests) {
            ListNode head = build(t);
            String before = toStr(head);
            String after  = toStr(sol.reverseList(head));
            System.out.printf("%-25s -> %s%n", before, after);
        }
    }
}

   //206
  //T.C:O(n)
 //S.C:O(1)
//Iterative In-Place Pointer Reversal (three-pointer / prev–curr–next) approach