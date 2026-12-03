class Solution {
    public ListNode reverseList(ListNode head) {

        ListNode prev = null;
        ListNode temp = head;

        while (temp != null) {

            // Save next node
            ListNode next = temp.next;

            // Reverse current pointer
            temp.next = prev;

            // Move prev forward
            prev = temp;

            // Move temp forward
            temp = next;
        }

        return prev;
    }
}
