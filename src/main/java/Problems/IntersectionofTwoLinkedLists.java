package Problems;

public class IntersectionofTwoLinkedLists {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    public static void main(String[] args) {

        ListNode shared1 = build(8, 4, 5);
        ListNode a1 = attach(build(4, 1), shared1);
        ListNode b1 = attach(build(5, 6, 1), shared1);
        print("Test 1", a1, b1);

        ListNode shared2 = build(2, 4);
        ListNode a2 = attach(build(1, 9, 1), shared2);
        ListNode b2 = attach(build(3), shared2);
        print("Test 2", a2, b2);

        print("Test 3", build(2, 6, 4), build(1, 5));

        ListNode shared4 = build(7, 8);
        print("Test 4", attach(build(1, 2, 3), shared4), shared4);

        ListNode same = build(1, 2, 3);
        print("Test 5", same, same);

        ListNode shared6 = build(99);
        print("Test 6", attach(build(1), shared6), attach(build(2, 3), shared6));
    }

    static ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        if (headA == null || headB == null) return null;

        ListNode a = headA, b = headB;
        while (a != b) {
            a = (a == null) ? headB : a.next;
            b = (b == null) ? headA : b.next;
        }
        return a;
    }

    // ===== helpers =====
    static ListNode build(int... vals) {
        ListNode dummy = new ListNode(0), cur = dummy;
        for (int v : vals) { cur.next = new ListNode(v); cur = cur.next; }
        return dummy.next;
    }

    /** Appends the SAME tail object to a prefix — this is what creates a real intersection. */
    static ListNode attach(ListNode prefix, ListNode sharedTail) {
        if (prefix == null) return sharedTail;
        ListNode cur = prefix;
        while (cur.next != null) cur = cur.next;
        cur.next = sharedTail;
        return prefix;
    }

    static void print(String label, ListNode a, ListNode b) {
        ListNode r = getIntersectionNode(a, b);
        System.out.printf("%s | A=%s  B=%s  →  intersection: %s%n",
                label, toStr(a), toStr(b), (r == null ? "null" : "node(" + r.val + ")"));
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

   //160
  //T.C:O(m + n)
 //S.C:O(1)
//Two Pointers with head switching approach