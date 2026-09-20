class Solution {
    public int reverseDegree(String s) {
        int so = 0;
        for (int i = 0;i<s.length();i++) {
            char ch = s.charAt(i);
            so+=(('z'-ch+1)*(i+1));
        }
        return so;
    }
}
