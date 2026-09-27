import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        List<Integer> result = new ArrayList<>();
        
        // Frequency array of size n + 1 (since numbers range from 1 to n)
        int[] freq = new int[nums.length + 1];

        for (int num : nums) {
            freq[num]++; // Count frequency of current number
            
            // If it reaches 2, we found a duplicate!
            if (freq[num] == 2) {
                result.add(num);
            }
        }

        return result;
    }
}
