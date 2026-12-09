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
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public TreeNode sortedListToBST(ListNode head) {
        if (head==null) return null;
        if (head.next == null) {
            return new TreeNode(head.val);
        }
        int n = 0;
        ListNode temp = head;
        while (temp!=null) {
            temp = temp.next;
            n++;
        }
        return divideandconquer(head,0,n-1);
        //finding the mid element
    }
    private TreeNode divideandconquer(ListNode node,int left,int right) {   
        int mid = left + (right-left)/2;
        if (left>right) return null;
        return new TreeNode(
            getValAt(node,mid),
            divideandconquer(node,left,mid-1),
            divideandconquer(node,mid+1,right)
        );
    }

    private int getValAt(ListNode head,int index) {
        ListNode curr = head;
        for (int i = 0;i<index;i++) {
            curr = curr.next;
        }
        return curr.val;
    }
}
