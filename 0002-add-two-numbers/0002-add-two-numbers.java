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

        ListNode result = new ListNode(0);
        ListNode temp = result;
        
        int carry = 0;

        // Continue until both linked lists are completely traversed
        while(l1 != null || l2 != null){

            int sum = 0 + carry;          // Start the sum with the previous carry

            if(l1 != null){               // If the first list has a node, add its value
                sum += l1.val;
                l1 = l1.next;
            }

            if(l2 != null){               // If the second list has a node, add its value
                sum += l2.val;
                l2 = l2.next;
            }

            carry = sum / 10;             // Calculate the carry for the next addition
            sum = sum % 10;               // Get the digit to store in the new node
            temp.next = new ListNode(sum);
            temp = temp.next;
        }

        // If a carry is still remaining, add it as the last node
        if(carry == 1){
            temp.next = new ListNode(1);
        }

        return result.next;
    }
}