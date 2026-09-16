class Solution {
    public int removeDuplicates(int[] nums) {
        int uniq[] = new int[nums.length];
        int u = 1 ;
        int flagged = 0;
        for (int i = 1 ;i<nums.length;i++) {
            if (nums[i]!=nums[i-1]) {
                nums[u++] = nums[i];
            }
            
        }
        return u;
    }
}
