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
        ListNode result = new ListNode();

        PriorityQueue<ListNode> heap = new PriorityQueue<>((a,b) -> a.val-b.val);
        //heap.addAll((Arrays.asList(lists)));
        for(ListNode l : lists)
            if(l != null)
                heap.add(l);
        ListNode i = result;
        while(!heap.isEmpty()){
            ListNode min = heap.peek();
            i.next = heap.remove();
            if(min.next != null)
                heap.add(min.next);
            i = i.next;
        }

        return result.next;
    }
}
