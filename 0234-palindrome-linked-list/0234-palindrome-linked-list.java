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
    public ListNode middleNode(ListNode head) {

        ListNode fast = head;
        ListNode slow = head;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;

        }
        return slow;
    }

        public ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode present = head;

        while(present != null){
        ListNode next = present.next;
        present.next = prev;
        prev = present;
        present = next;       
        }
        return prev;

        
    }

    public boolean isPalindrome(ListNode head) {
        ListNode mid = middleNode(head);
        ListNode secondhead =  reverseList(mid);
        ListNode forereverse = secondhead;

        while(head != null && secondhead != null){
            if(head.val != secondhead.val){
                break;
            }
            head = head.next;
            secondhead = secondhead.next;
        }
        reverseList(forereverse);

        if(head == null || secondhead == null){
            return true;
        }
        return false;
    }
}