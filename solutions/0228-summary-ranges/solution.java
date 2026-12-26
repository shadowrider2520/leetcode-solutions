import java.util.ArrayList;
import java.util.List;
class Solution {
    public List<String> summaryRanges(int[] nums) {
         List<String> arr = new ArrayList<>(); 
     if (nums.length==0) {
        return arr;
     }
     int start = nums[0];
     int si = 0;
     for (int i = 0;i<nums.length;i++) {
        if (i+1 == nums.length || (long)nums[i+1]-nums[i]!=1L ) {
           if (start==nums[i]) {
            arr.add(String.valueOf(start));
           }
           else {
            arr.add(start + "->" + nums[i]);
           }
           if (i+1<nums.length) {
            start = nums[i+1];
           }
        }
     }
     return arr;
    }

}
