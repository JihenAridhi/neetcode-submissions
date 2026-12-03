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
    public ListNode reverseKGroup(ListNode head, int k) {

        ListNode node = head, kHead = head;
        ListNode kTail = new ListNode();
        int i = 0;
        while (node != null) {
            if (i % k == 0) {
                kHead = node;
            }
            if (i % k == k - 1) {
                if (i / k == 0) {
                    head = node;
                }
                //ListNode next = node.next;
                ListNode reverse = node.next, pointer = kHead;
                while (reverse != node) {
                    ListNode next = pointer.next;
                    pointer.next = reverse;
                    reverse = pointer;
                    pointer = next;
                }
                kTail.next = node;
                kTail = kHead;
                node = kTail;
            }
            node = node.next;
            i++;
        }

        return head;
    }
}
