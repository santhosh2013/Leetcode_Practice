package Problems;

public class ReverseNodesinkGroup {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    public static void main(String[] args) {
        System.out.println("Test 1 (k=2): " + toStr(reverseKGroup(build(1,2,3,4,5), 2)));
        System.out.println("Test 2 (k=3): " + toStr(reverseKGroup(build(1,2,3,4,5), 3)));
        System.out.println("Test 3 (k=1): " + toStr(reverseKGroup(build(1,2,3,4,5), 1)));
        System.out.println("Test 4 (k=5): " + toStr(reverseKGroup(build(1,2,3,4,5), 5)));
        System.out.println("Test 5 (k=6): " + toStr(reverseKGroup(build(1,2,3,4,5), 6)));
        System.out.println("Test 6 (k=2): " + toStr(reverseKGroup(build(1,2,3,4,5,6), 2)));
        System.out.println("Test 7 single:" + toStr(reverseKGroup(build(1), 1)));
    }
    //Main
    static ListNode reverseKGroup(ListNode head, int k) {
        if (head == null || k == 1) return head;

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode cur = dummy, nex = dummy, pre = dummy;

        int count = 0;
        while (cur.next != null) { cur = cur.next; count++; }

        while (count >= k) {
            cur = pre.next;
            nex = cur.next;
            for (int i = 1; i < k; i++) {
                cur.next = nex.next;
                nex.next = pre.next;
                pre.next = nex;
                nex = cur.next;
            }
            pre = cur;
            count -= k;
        }
        return dummy.next;
    }

    static ListNode build(int... vals) {
        ListNode dummy = new ListNode(0), cur = dummy;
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

   //25
  //T.C:O(n)
 //S.C:O(1)
//Iterative head-insertion with dummy node approach