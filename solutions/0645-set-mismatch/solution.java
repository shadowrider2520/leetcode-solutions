class Solution {
    public int[] findErrorNums(int[] nums) {
           int i = 0;
           int [] result;
           while (i<nums.length){
            int ci = nums[i] - 1;
            if (nums[i]!=nums[ci]) {
                int temp = nums[i];
                nums[i] = nums[ci];
                nums[ci] = temp;
            }
            else {
                i++;
            }}
            for (int index = 0;index<nums.length;index++) {
                if (nums[index]!=index+1) {
                    return new int[]{nums[index],index+1};
                }
            }
         return new int[]{-1,1};
    }
}
