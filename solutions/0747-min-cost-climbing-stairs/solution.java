class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int prev2 = 0;
        int prev1 = 0;
        for (int i = 2;i<cost.length+1;i++) {
            int current = func(prev1,prev2,cost,i);
            prev2 = prev1;
            prev1 = current;
        }
        return prev1;
    }
    public int func(int prev1,int prev2,int [] cost,int i) {
        prev1 = prev1 + cost[i-1];
        prev2 = prev2 + cost[i-2];
        return Math.min(prev1,prev2);
    }
}
