package Problems;

public class RotateList {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    public static void main(String[] args) {
        System.out.println("Test 1 [1,2,3,4,5] k=2:  " + toStr(rotateRight(build(1,2,3,4,5), 2)));
        System.out.println("Test 2 [0,1,2] k=4:      " + toStr(rotateRight(build(0,1,2), 4)));
        System.out.println("Test 3 [1,2,3] k=3:      " + toStr(rotateRight(build(1,2,3), 3)));
        System.out.println("Test 4 [1,2] k=0:        " + toStr(rotateRight(build(1,2), 0)));
        System.out.println("Test 5 [1] k=99:         " + toStr(rotateRight(build(1), 99)));
        System.out.println("Test 6 empty k=1:        " + toStr(rotateRight(null, 1)));
        System.out.println("Test 7 [1,2,3,4,5] k=7:  " + toStr(rotateRight(build(1,2,3,4,5), 7)));
        System.out.println("Test 8 [1,2] k=2000000000:" + toStr(rotateRight(build(1,2), 2000000000)));
    }

    static ListNode rotateRight(ListNode head, int k) {
        if (head == null || head.next == null || k == 0) return head;

        ListNode cur = head;
        int len = 1;
        while (cur.next != null) { len++; cur = cur.next; }  // cur = tail

        cur.next = head;        // close the ring
        k = k % len;            // discard full rotations
        k = len - k;            // steps from tail to the NEW tail

        while (k-- > 0) cur = cur.next;

        head = cur.next;        // new head
        cur.next = null;        // break the ring
        return head;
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

   //61
  //T.C:O(n)
 //S.C:O(1)
//Close into a ring, walk 'len − k % len', cut approach