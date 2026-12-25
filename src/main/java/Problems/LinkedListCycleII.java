package Problems;

public class LinkedListCycleII {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    public static void main(String[] args) {
        report("Test 1 [3,2,0,-4] pos=1", buildCycle(1, 3,2,0,-4));
        report("Test 2 [1,2] pos=0",     buildCycle(0, 1,2));
        report("Test 3 [1] pos=-1",      buildCycle(-1, 1));
        report("Test 4 [1] pos=0",       buildCycle(0, 1));
        report("Test 5 [1,2,3] pos=-1",  buildCycle(-1, 1,2,3));
        report("Test 6 [1,2,3,4] pos=2", buildCycle(2, 1,2,3,4));
        report("Test 7 [1,2,3,4] pos=0", buildCycle(0, 1,2,3,4));
        report("Test 8 empty",           null);
    }
    //Main
    static ListNode detectCycle(ListNode head) {
        if (head == null || head.next == null) return null;

        ListNode slow = head, fast = head, entry = head;

        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                while (slow != entry) {
                    slow = slow.next;
                    entry = entry.next;
                }
                return entry;
            }
        }
        return null;
    }

    /** pos = index the tail links back to; -1 means no cycle. */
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

    static void report(String label, ListNode head) {
        ListNode r = detectCycle(head);
        System.out.printf("%-24s → %s%n", label,
                (r == null ? "null (no cycle)" : "cycle starts at node(" + r.val + ")"));
    }
}

   //142
  //T.C:O(n)
 //S.C:O(1)
//Floyd's Cycle Detection, two-phase approach