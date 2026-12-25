package Problems;

public class AddTwoNumbers {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    public static void main(String[] args) {
        System.out.println("Test 1: " + toStr(addTwoNumbers(build(2,4,3), build(5,6,4))));
        System.out.println("Test 2: " + toStr(addTwoNumbers(build(0), build(0))));
        System.out.println("Test 3: " + toStr(addTwoNumbers(
                build(9,9,9,9,9,9,9), build(9,9,9,9))));
        System.out.println("Test 4: " + toStr(addTwoNumbers(build(9,9), build(1))));
        System.out.println("Test 5: " + toStr(addTwoNumbers(build(5), build(5))));
        System.out.println("Test 6: " + toStr(addTwoNumbers(build(1,8), build(0))));
    }
    //Main
    static ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0), cur = dummy;
        int carry = 0;

        while (l1 != null || l2 != null || carry != 0) {
            int sum = carry;
            if (l1 != null) { sum += l1.val; l1 = l1.next; }
            if (l2 != null) { sum += l2.val; l2 = l2.next; }

            carry = sum / 10;
            cur.next = new ListNode(sum % 10);
            cur = cur.next;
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

   //2
  //T.C:O(max(m, n))
 //S.C:O(max(m, n)) for output, O(1) extra
//Elementary addition with carry + dummy node approach