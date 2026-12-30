/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode curr1 = l1;
        ListNode curr2 = l2;
        ListNode result = new ListNode(-1);
        ListNode tail = result;
        int carry = 0;

        while (curr1 != null && curr2 != null) {
            int sum = curr1.val + curr2.val + carry;
            carry = sum / 10;
            int x = sum % 10;
            ListNode temp = new ListNode(x);
            tail.next = temp;
            tail = temp;
            curr1 = curr1.next;
            curr2 = curr2.next;
        }

        while (curr1 != null) {
            int sum = curr1.val + carry;
            carry = sum / 10;
            int x = sum % 10;
            ListNode temp = new ListNode(x);
            tail.next = temp;
            tail = temp;
            curr1 = curr1.next;
        }

        while (curr2 != null) {
            int sum = curr2.val + carry;
            carry = sum / 10;
            int x = sum % 10;
            ListNode temp = new ListNode(x);
            tail.next = temp;
            tail = temp;
            curr2 = curr2.next;
        }


        if (carry > 0) {
            ListNode x = new ListNode(carry);
            tail.next = x;
            tail = x;
        }

        return result.next;
    }
}
