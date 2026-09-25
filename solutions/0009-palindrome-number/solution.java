class Solution {
    public boolean isPalindrome(int x) {
        if (x<0) return false;
        int reverse = 0;
        int n = x;
        
        while (n!=0) {
            int digit = n%10;
            reverse = reverse*10 + digit;
            n = n/10;
        }
        return reverse==x;
    }
}
