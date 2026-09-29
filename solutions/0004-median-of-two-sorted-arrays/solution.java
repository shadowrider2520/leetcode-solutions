class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
     int[] nums = new int[nums1.length + nums2.length];
     int i = 0;
     int j = 0;
     int u = 0;
     while (i<nums1.length && j<nums2.length) {
        nums[u++] = (nums1[i]<nums2[j])?(nums1[i++]):nums2[j++];

     }

     while (i<nums1.length) {
        nums[u++] = nums1[i++];
     }
     while (j<nums2.length) {
        nums[u++] = nums2[j++];
     }

    if (nums.length%2==1) {
        return nums[nums.length/2];
    }
    else {
        return (nums[(nums.length/2)-1] + nums[nums.length/2])/2.0;
    }
    }
}
