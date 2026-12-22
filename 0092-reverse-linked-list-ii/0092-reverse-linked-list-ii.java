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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode dummy = new ListNode();
        dummy.next = head;

        ListNode temp = dummy;
        ListNode curr = head;

        for(int i=0; i<left-1; i++){
            temp = temp.next;
            curr = temp.next;
        }

        ListNode subListHead = curr;
        ListNode prev = null;
        for(int i=0; i<(right-left)+1; i++){
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        temp.next = prev;
        subListHead.next = curr;
        return dummy.next;   
    }
}