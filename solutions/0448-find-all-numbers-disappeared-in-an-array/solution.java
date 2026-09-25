import java.util.ArrayList;
class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        List<Integer> result = new ArrayList<>();
        int i = 0;
        while (i<nums.length) {
            int ci = nums[i]-1;
            if (nums[i]!=nums[ci]) {
                int temp = nums[i];
                nums[i] = nums[ci];
                nums[ci] = temp;
            }
            else {
                i++;
            }
        }
        for (int j = 0;j<nums.length;j++) {
            if (nums[j]!=(j+1)) {
                result.add(j+1);
            }
        }
        return result;
    }
}
