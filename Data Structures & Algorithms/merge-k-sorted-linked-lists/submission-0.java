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
    public ListNode mergeKLists(ListNode[] lists) {
        ListNode mergedList = new ListNode();

        for(ListNode list : lists){
            ListNode i=mergedList, j=list;
            while(i.next!=null && j!=null){
                if(j.val < i.next.val){
                    ListNode next = j.next;
                    j.next = i.next;
                    i.next = j;
                    j = next;
                }
                else
                    i = i.next;
            }
            if(i.next == null)
                i.next = j;
            
        }

        return mergedList.next;
    }
}
