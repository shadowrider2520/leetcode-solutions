import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Solution {
    public List<Integer> addToArrayForm(int[] num, int k) {
        List<Integer> result = new ArrayList<>();
        int i = num.length - 1;

        // Process from right to left as long as there are digits in num OR remaining k
        while (i >= 0 || k > 0) {
            if (i >= 0) {
                k += num[i]; // Add the current digit to k
                i--;
            }

            result.add(k % 10); // Extract the last digit and add to list
            k /= 10;            // Carry over the rest
        }

        // Reverse the list since digits were added from right to left
        Collections.reverse(result);
        return result;
    }
}
