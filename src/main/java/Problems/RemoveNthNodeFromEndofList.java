package Problems;

public class RemoveNthNodeFromEndofList {

    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
    }

    public static void main(String[] args) {
        System.out.println("Test 1: " + toStr(removeNthFromEnd(build(1,2,3,4,5), 2)));
        System.out.println("Test 2: " + toStr(removeNthFromEnd(build(1), 1)));
        System.out.println("Test 3: " + toStr(removeNthFromEnd(build(1,2), 1)));
        System.out.println("Test 4: " + toStr(removeNthFromEnd(build(1,2), 2)));
        System.out.println("Test 5: " + toStr(removeNthFromEnd(build(1,2,3,4,5), 5)));
    }
    //Main
    static ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode start = new ListNode();
        start.next = head;
        ListNode fast = start, slow = start;

        for (int i = 1; i <= n; i++) fast = fast.next;

        while (fast.next != null) {
            fast = fast.next;
            slow = slow.next;
        }
        slow.next = slow.next.next;
        return start.next;
    }

    static ListNode build(int... vals) {
        ListNode dummy = new ListNode(), cur = dummy;
        for (int v : vals) { cur.next = new ListNode(v); cur = cur.next; }
        return dummy.next;
    }

    static String toStr(ListNode head) {
        StringBuilder sb = new StringBuilder("[");
        while (head != null) {
            sb.append(head.val);
            if (head.next != null) sb.append(",");
            head = head.next;
        }
        return sb.append("]").toString();
    }
}

   //19
  //T.C:O(L) — one pass
 //S.C:O(1)
//Two Pointers with Dummy Node (fixed-gap / slow-fast) approach