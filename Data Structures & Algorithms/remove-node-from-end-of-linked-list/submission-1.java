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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode temp = head;
        int length = 0;
        while (temp != null) {
            length++;
            temp = temp.next;
        }

        if (length == 1) {
            return null;
        }


        int targetIndex = length - n;

        if (targetIndex == 0) {
            return head.next;
        }
        int index = 0;
        temp = head;
        while (index < targetIndex - 1) {
            temp = temp.next;
            index++;
        }
        ListNode next = temp.next;
        temp.next = next.next;
        return head;
    }
}
