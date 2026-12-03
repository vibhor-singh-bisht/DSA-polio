class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {

        // Create a dummy node to act as the starting point
        // We will attach the merged list after this node
        ListNode dummy = new ListNode(-1);

        // prev keeps track of the last node in our merged list
        ListNode prev = dummy;

        // Continue until one of the two lists becomes empty
        while (list1 != null && list2 != null) {

            // Compare the current values of both lists
            if (list1.val < list2.val) {

                // Attach the smaller node (from list1) to merged list
                prev.next = list1;

                // Move list1 forward
                list1 = list1.next;

            } else {

                // Attach the smaller node (from list2) to merged list
                prev.next = list2;

                // Move list2 forward
                list2 = list2.next;
            }

            // Move prev forward to the node we just attached
            prev = prev.next;
        }

        // One list is now empty.
        // Attach the remaining nodes of the other list directly
        if (list1 == null) {
            prev.next = list2;
        } else {
            prev.next = list1;
        }

        // dummy itself is not part of the answer
        // Return the actual beginning of the merged list
        return dummy.next;
    }
}