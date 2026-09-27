class Solution {
    public boolean validPalindrome(String s) {
        s = s.toLowerCase();
        char[] m = s.toCharArray();
        int left = 0;
        int c = 0;
        int right = m.length - 1;

        // Saved pointers for backtracking when we hit a mismatch
        int savedLeft = -1, savedRight = -1;

        while (left < right) {
            if (m[left] != m[right]) {
                if (c == 2) {
                    return false; // Both skip attempts failed
                }
                
                if (c == 0) {
                    // First mismatch: save position and try skipping 'left'
                    savedLeft = left;
                    savedRight = right;
                    c = 1;
                    left++; 
                } else if (c == 1) {
                    // Skipping 'left' failed later! Reset to saved state and try skipping 'right'
                    left = savedLeft;
                    right = savedRight - 1;
                    c = 2;
                }
            } else {
                left++;
                right--;
            }
        }
        return true;
    }
}
