package Problems;

public class LinkedListCycle {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    public static void main(String[] args) {
        System.out.println("Test 1 [3,2,0,-4] pos=1: " + hasCycle(buildCycle(1, 3,2,0,-4)));
        System.out.println("Test 2 [1,2] pos=0:      " + hasCycle(buildCycle(0, 1,2)));
        System.out.println("Test 3 [1] pos=-1:       " + hasCycle(buildCycle(-1, 1)));
        System.out.println("Test 4 [1,2] pos=-1:     " + hasCycle(buildCycle(-1, 1,2)));
        System.out.println("Test 5 [1,2,3] pos=-1:   " + hasCycle(buildCycle(-1, 1,2,3)));
        System.out.println("Test 6 [1] pos=0:        " + hasCycle(buildCycle(0, 1)));
        System.out.println("Test 7 empty:            " + hasCycle(null));
    }

    static boolean hasCycle(ListNode head) {
        if (head == null || head.next == null) return false;

        ListNode fast = head, slow = head;
        while (fast.next != null && fast.next.next != null) {
            fast = fast.next.next;
            slow = slow.next;
            if (fast == slow) return true;
        }
        return false;
    }

    static ListNode buildCycle(int pos, int... vals) {
        if (vals.length == 0) return null;
        ListNode dummy = new ListNode(0), cur = dummy, cycleNode = null;

        for (int i = 0; i < vals.length; i++) {
            cur.next = new ListNode(vals[i]);
            cur = cur.next;
            if (i == pos) cycleNode = cur;
        }
        cur.next = cycleNode;
        return dummy.next;
    }
}

   //141
  //T.C:O(n)
 //S.C:O(1)
//Floyd's Cycle Detection (Tortoise & Hare) approach
