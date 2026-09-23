class Solution {
    public int lengthOfLastWord(String s) {
        String[] words = s.trim().split("\\s+");  // remove leading/trailing spaces & split on any whitespace
        return words[words.length - 1].length();
    }
}
