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
    public ListNode rotateRight(ListNode head, int k) {
        int count = 1;
        ListNode temp = head;
        if (head==null || head.next==null || k==0) return head;
        while (temp.next!=null) {
            
            temp = temp.next;
            count++;
        }
        k = k%count;
        if (k==0) return head;
        temp.next = head;
        ListNode new_head = head;
        for (int i = 0;i<count-k-1;i++) {
            new_head = new_head.next;
        }
        ListNode nh = new_head.next;
        new_head.next = null;
        return nh;
    }
   
}
