class Solution {
    public int maxArea(int[] height) {
        int left = 0;
        int right = height.length-1;
        int ma = Math.min(height[left],height[right])*Math.abs(right-left);
        while (left<right) {
            int a = Math.min(height[left],height[right])*Math.abs(right-left);
            if (a>ma) {
                ma = a;
            }
            if (height[left]<height[right]) {
                left++;
            }
            else {
                right--;
            }
        }
        return ma;
    }
}
