class Solution {
    public int mySqrt(int x) {
        if (x < 2) return x;

        long r = x;                 // use long to avoid overflow
        while (r * r > x) {
            r = (r + x / r) / 2;
        }
        return (int) r;
    }
}
