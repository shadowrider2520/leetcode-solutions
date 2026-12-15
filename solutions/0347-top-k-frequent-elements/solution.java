import java.util.*;
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> freq = new HashMap<>();
        int [] result = new int[k];
        for (int num:nums) {
            freq.put(num,freq.getOrDefault(num,0)+1);
        }

        List<Integer>[] bucket = new List[nums.length+1];
        for (Map.Entry<Integer,Integer> entry:freq.entrySet()) {
            int element = entry.getKey();
            int frequency = entry.getValue();
            if (bucket[frequency]==null) {
                bucket[frequency] = new ArrayList<>();
            }
            bucket[frequency].add(element);
        }
        int m = 0;
        for (int i = nums.length;i>=1 && m<k;i--) {
            if (bucket[i]==null) {
                continue;
            }
            else {
                for (int element:bucket[i]) {
                if (m==k) break;
                else {
                result[m++] = element;
                }
                }
            }
            
        }
            return result;
    }
}
