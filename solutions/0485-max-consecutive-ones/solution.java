class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int len =  0;
        int maxlen = 0;
        for (int i = 0;i<nums.length;i++) {
            if (nums[i]==1) {
                len+=1;
                maxlen = Math.max(maxlen,len);
            }
            else {
                len = 0;
            }
        }
        return maxlen;
    }
}
