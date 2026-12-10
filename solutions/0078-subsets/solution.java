import java.util.ArrayList;
import java.util.List;
class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> results = new ArrayList<>();
        List<Integer> currentPath = new ArrayList<>();
        backtrack(nums,0,currentPath,results);
        return results;
    }

    public void backtrack(
        int[] nums,
        int startIndex,
        List<Integer> currentPath,
        List<List<Integer>> results) {
        results.add(new ArrayList<>(currentPath));
        for (int i = startIndex;i<nums.length;i++) {
            currentPath.add(nums[i]);
            backtrack(nums,i+1,currentPath,results);
            currentPath.remove(currentPath.size()-1);
        }
    }
}
