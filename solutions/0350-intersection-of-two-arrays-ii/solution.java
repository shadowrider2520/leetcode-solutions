
import java.util.Arrays;
class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        Arrays.sort(nums1);
        Arrays.sort(nums2);
        int i = 0;
        int j = 0;
        int k = 0;
        int [] nums = new int[Math.min(nums1.length,nums2.length)];
        while (i<nums1.length  && j<nums2.length) {
            if (nums1[i]<nums2[j]) {
                i++;
            }
            else if (nums1[i]>nums2[j]) {
                j++;
            }
            else {
                nums[k++] = nums1[i];
                i++;
                j++;
            }
        }
            return Arrays.copyOf(nums,k);
    }

}
