class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) return false;

        Map<Character, Integer> need = new HashMap<>();
        Map<Character, Integer> window = new HashMap<>();

        for (char c:s1.toCharArray()) {
            if (need.containsKey(c)) {
                need.put(c,need.get(c)+1);
            }
            else {
                need.put(c,1);
            }
        }
        for (int i = 0;i<s1.length();i++) {
            char c = s2.charAt(i);
            if (window.containsKey(c)) {
                window.put(c,window.get(c)+1);
            }
            else {
                window.put(c,1);
            }
        }
        if (need.equals(window)) return true;
        for (int right = s1.length();right<s2.length();right++) {
            if (window.containsKey(s2.charAt(right))) {
                window.put(s2.charAt(right),window.get(s2.charAt(right))+1);
            }
            else {
                window.put(s2.charAt(right),1);
            }
            char remove = s2.charAt(right - s1.length());
            window.put(remove, window.get(remove) - 1);
            if (window.get(remove) == 0) {
                window.remove(remove);          // ← important
            }
            if (need.equals(window)) return true;
            }

        return false;
    }
}
