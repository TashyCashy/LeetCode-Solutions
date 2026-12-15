class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        if (n == 0)
            return 0;
        if (n == 1)
            return cost[0];

        int[] dp = new int[n];
        int prev2 = cost[0];
        int prev1 = cost[1];

        for (int i = 2; i < n; i++) {
            int current = Math.min(prev2, prev1) + cost[i];
            prev2 = prev1;
            prev1 = current;
        }           
        return Math.min(prev2, prev1);
    }
}