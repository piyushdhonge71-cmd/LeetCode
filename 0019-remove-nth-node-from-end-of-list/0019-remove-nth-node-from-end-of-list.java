class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {

        ListNode temp = head;
        int len = 0;

        while(temp != null){
            temp = temp.next;
            len++;
        }

        if(n == len){
            return head.next;
        }

        int endLen = len - n;

        temp = head;
        int count = 0;

        while(count < endLen - 1){
            temp = temp.next;
            count++;
        }

        temp.next = temp.next.next;

        return head;
    }
}