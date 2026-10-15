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
    public int helper(ListNode node) {
        if (node==null) {
            return 0;
        }
        int carry = helper(node.next);
        int total = node.val*2+carry;
        node.val = total%10;
        return (int)total/10;
    }
    public ListNode doubleIt(ListNode head) {
        int carry = helper(head);
        if (carry==1) {
            ListNode new_head = new ListNode(1);
            new_head.next = head;
            return new_head;
        }
        return head;
    }
}
