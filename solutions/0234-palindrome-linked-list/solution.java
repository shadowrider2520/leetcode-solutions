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
    public boolean isPalindrome(ListNode head) {
       if (head==null || head.next==null) return true;
       ListNode slow = head;
       ListNode fast = head;
       while (fast.next!=null && fast.next.next!=null) {
        slow = slow.next;
        fast = fast.next.next;
       } 
       ListNode sh = reverse(slow.next);
       ListNode fh = head;
       ListNode p1 = fh;
       ListNode p2 = sh;
       while (p2!=null) {
        if (p1.val!=p2.val) {
            return false;
        }
        p1 = p1.next;
        p2 = p2.next;
       }
       return true;
    }
    public ListNode reverse(ListNode head) {
        ListNode prev= null;
        ListNode curr = head;
        while (curr!=null) {
            ListNode Next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = Next;
        }
        return prev;
    }
}
