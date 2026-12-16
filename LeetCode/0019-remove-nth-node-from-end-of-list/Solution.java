class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {

        int count = 0;
        ListNode temp = head;

        // Count total nodes
        while(temp != null) {
            count++;
            temp = temp.next;
        }

        // If head itself needs to be deleted
        if(count == n) {
            return head.next;
        }

        // Find previous node
        temp = head;

        for(int i = 1; i < count - n; i++) {
            temp = temp.next;
        }

        // Delete node
        temp.next = temp.next.next;

        return head;
    }
}