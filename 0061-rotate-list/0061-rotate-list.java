
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) {
 *         this.val = val;
 *         this.next = next;
 *     }
 * }
 */
class Solution {
    public ListNode rotateRight(ListNode head, int k) {

        // Handle edge cases
        if (head == null || head.next == null || k == 0) {
            return head;
        }

        // Step 1: Calculate the size of the linked list
        int size = 0;
        ListNode curr = head;

        while (curr != null) {
            curr = curr.next;
            size++;
        }

        // Step 2: Calculate effective rotation
        k = k % size;
        k = size - k;

        // If no rotation is needed
        if (k == size) {
            return head;
        }

        // Step 3: Find the node before the new head
        curr = head;

        while (k > 1) {
            curr = curr.next;
            k--;
        }

        // Step 4: Break the linked list
        ListNode front = curr.next;
        curr.next = null;

        // Step 5: Connect the last node to the original head
        curr = front;

        while (curr.next != null) {
            curr = curr.next;
        }

        curr.next = head;

        // Step 6: Return the new head
        return front;
    }
}