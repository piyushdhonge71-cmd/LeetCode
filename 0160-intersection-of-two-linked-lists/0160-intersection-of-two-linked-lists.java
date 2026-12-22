/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        
        int L1 = 0;
        int L2 = 0;

        ListNode temp1 = headA;
        ListNode temp2 = headB;

        while(temp1 != null){
            temp1 = temp1.next;
            L1++;
        }

        while(temp2 != null){
            temp2 = temp2.next;
            L2++;
        }

        temp1 = headA;
        temp2 = headB;
        
        if(L1 > L2){
            int len = L1 - L2;
            while(len > 0){
                temp1 = temp1.next;
                len--;
            }
        }
        if(L2 > L1){
            int len = L2 - L1;
            while(len > 0){
                temp2 = temp2.next;
                len--;
            }
        }
        while(temp1 != null){
            if(temp1 == temp2){
                return temp1;
            }
            temp1 = temp1.next;
            temp2 = temp2.next;
        }
        return null;
    }
}