package Problems;

public class DeleteNodeinaLinkedList {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    public static void main(String[] args) {
        ListNode head1 = build(4, 5, 1, 9);
        deleteNode(find(head1, 5));
        System.out.println("Test 1: " + toStr(head1));

        ListNode head2 = build(4, 5, 1, 9);
        deleteNode(find(head2, 1));
        System.out.println("Test 2: " + toStr(head2));

        ListNode head3 = build(1, 2, 3);
        deleteNode(head3);
        System.out.println("Test 3: " + toStr(head3));

        ListNode head4 = build(0, 1);
        deleteNode(head4);
        System.out.println("Test 4: " + toStr(head4));
    }
    //Main
    static void deleteNode(ListNode node) {
        node.val  = node.next.val;
        node.next = node.next.next;
    }

    static ListNode build(int... vals) {
        ListNode dummy = new ListNode(0), cur = dummy;
        for (int v : vals) { cur.next = new ListNode(v); cur = cur.next; }
        return dummy.next;
    }

    static ListNode find(ListNode head, int target) {
        while (head != null && head.val != target) head = head.next;
        return head;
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

   //237
  //T.C:O(1)
 //S.C:O(1)
//Copy-Next-Value (node impersonation) approach