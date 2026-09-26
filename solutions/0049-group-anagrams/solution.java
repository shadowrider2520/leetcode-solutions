import java.util.*;

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> result = new ArrayList<>();
        boolean[] used = new boolean[strs.length];   // to remember which words we already used

        for (int i = 0; i < strs.length; i++) {
            if (used[i] == true) {
                continue;   // skip if already added to some group
            }

            // Start a new group with current word
            List<String> group = new ArrayList<>();
            group.add(strs[i]);
            used[i] = true;

            // Check all words after it
            for (int j = i + 1; j < strs.length; j++) {
                if (used[j] == false && isAnagram(strs[i], strs[j])) {
                    group.add(strs[j]);
                    used[j] = true;
                }
            }

            result.add(group);  // add the completed group
        }

        return result;
    }

    // Simple Anagram Checker using Frequency Count
    private boolean isAnagram(String a, String b) {
        if (a.length() != b.length()) return false;

        int[] freq = new int[26];

        // Count characters of first string
        for (int i = 0; i < a.length(); i++) {
            freq[a.charAt(i) - 'a']++;
        }

        // Subtract characters of second string
        for (int i = 0; i < b.length(); i++) {
            freq[b.charAt(i) - 'a']--;
        }

        // If all frequencies are zero → they are anagrams
        for (int i = 0; i < 26; i++) {
            if (freq[i] != 0) return false;
        }

        return true;
    }
}
