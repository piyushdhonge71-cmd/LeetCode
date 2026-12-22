class Solution {
    public void reorderList(ListNode head) {

        if(head == null || head.next == null){
            return;
        }

        // Find middle
        int len = 0;
        ListNode temp = head;

        while(temp != null){
            temp = temp.next;
            len++;
        }

        temp = head;
        int mid = len / 2;
        int count = 0;

        while(count < mid){
            temp = temp.next;
            count++;
        }

        ListNode head2 = temp.next;
        temp.next = null;

        //Reverse second half
        ListNode prev = null;
        ListNode curr = head2;

        while(curr != null){
            ListNode temp2 = curr.next;
            curr.next = prev;
            prev = curr;
            curr = temp2;
        }

        //Merge both halves
        ListNode headFirst = head;
        ListNode headSecond = prev;

        while(headFirst != null && headSecond != null){

            ListNode next1 = headFirst.next;
            ListNode next2 = headSecond.next;

            headFirst.next = headSecond;
            headSecond.next = next1;

            headFirst = next1;
            headSecond = next2;
        }
    }
}