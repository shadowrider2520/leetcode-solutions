class Solution {
    public int maxSubArray(int[] nums) {
        return divideandconquer(nums,0,nums.length-1);
    }

    public int divideandconquer(int[]nums,int left,int right) {
        if (left>right) {
            return Integer.MIN_VALUE;
        }
        if (left==right) {
            return nums[left];
        }
        int mid = left + (right-left)/2;
        int lm = divideandconquer(nums,left,mid);
        int rm = divideandconquer(nums,mid+1,right);
        int summax = maxCrossingSum(nums,left,mid,right);
        return Math.max(summax,(Math.max(lm,rm)));
    }
    public int maxCrossingSum(int[]arr,int left,int mid,int right) {   
        int ls = Integer.MIN_VALUE;
        int rs = Integer.MIN_VALUE;
        int sum = 0;
        for (int i = mid;i>=left;i--) {
            sum+=arr[i];
            ls =Math.max(ls,sum);
        }
        sum = 0;
        for (int i = mid+1;i<=right;i++) {
            sum+=arr[i];
            rs = Math.max(rs,sum);
        }
        return ls+rs;
    } 
}
