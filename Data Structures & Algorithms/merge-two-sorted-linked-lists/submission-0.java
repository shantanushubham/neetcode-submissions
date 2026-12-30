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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode resultListHead = new ListNode(-1);
        ListNode tailNode = resultListHead;

        ListNode l1Node = list1;
        ListNode l2Node = list2;

        while (l1Node != null && l2Node != null) {
            ListNode node;
            if (l1Node.val < l2Node.val) {
                node = new ListNode(l1Node.val);
                l1Node = l1Node.next;
            } else {
                node = new ListNode(l2Node.val);
                l2Node = l2Node.next;
            }
            tailNode.next = node;
            tailNode = node;
        }

        while (l1Node != null) {
            ListNode node = new ListNode(l1Node.val);
            tailNode.next = node;
            tailNode = node;
            l1Node = l1Node.next;
        }

        while (l2Node != null) {
            ListNode node = new ListNode(l2Node.val);
            tailNode.next = node;
            tailNode = node;
            l2Node = l2Node.next;
        }

        return resultListHead.next;
    }
}