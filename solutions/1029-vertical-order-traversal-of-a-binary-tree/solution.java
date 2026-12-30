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
import java.util.List;
import java.util.ArrayList;
class Solution {
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        List<int[]> result = new ArrayList<>();
        nameNodes(root,0,0,result);
        return groupNodes(result);
    }
    void nameNodes(TreeNode node,int row,int col,List<int[]> list){
        if (node==null) return;
        list.add(new int[]{row,col,node.val});
        nameNodes(node.left,row+1,col-1,list);
        nameNodes(node.right,row+1,col+1,list);
    }
    List<List<Integer>> groupNodes(List<int[]> list) {
        list.sort(
            (a,b) -> {
                if (a[1]!=b[1]) return Integer.compare(a[1],b[1]);
                if (a[0]!=b[0]) return Integer.compare(a[0],b[0]);
                return Integer.compare(a[2],b[2]);
            }
        );
        List<List<Integer>> ans = new ArrayList<>();
        int pcol=Integer.MIN_VALUE;
        for (int[]node:list) {
            if (node[1]!=pcol) {
                ans.add(new ArrayList<>());
                pcol = node[1];
            }
            ans.get(ans.size()-1).add(node[2]);
        }
        return ans;
    }
}
