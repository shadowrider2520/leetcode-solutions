class Solution {
    public String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) return "";
        if (strs.length == 1) return strs[0];

        // Step 1: Merge all strings into one using '#'
        String merged = String.join("#", strs);

        // Step 2: Store the starting index of each word inside the merged string
        int[] wordStarts = new int[strs.length];
        wordStarts[0] = 0; // First word starts at index 0
        
        int wordCount = 1;
        for (int i = 0; i < merged.length(); i++) {
            if (merged.charAt(i) == '#') {
                wordStarts[wordCount] = i + 1; // Word starts right after '#'
                wordCount++;
            }
        }

        // Step 3: Compare characters starting from index 0 across all words
        StringBuilder prefix = new StringBuilder();
        int offset = 0; // Steps forward from each word's start position

        while (true) {
            // Get the character from the first word at the current offset
            int firstWordIndex = wordStarts[0] + offset;
            if (firstWordIndex >= merged.length() || merged.charAt(firstWordIndex) == '#') {
                break; // Reached end of the first word
            }
            char currentChar = merged.charAt(firstWordIndex);

            // Compare with the character at the same offset in all other words
            boolean match = true;
            for (int k = 1; k < wordStarts.length; k++) {
                int compareIndex = wordStarts[k] + offset;

                // Check if out of bounds, hit '#', or mismatched character
                if (compareIndex >= merged.length() || 
                    merged.charAt(compareIndex) == '#' || 
                    merged.charAt(compareIndex) != currentChar) {
                    match = false;
                    break; // Continuity broken!
                }
            }

            // If all words matched this character, keep it and move forward
            if (match) {
                prefix.append(currentChar);
                offset++;
            } else {
                break; // Stop immediately on first mismatch
            }
        }

        return prefix.toString();
    }
}
