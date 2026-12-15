class Solution {
    public int climbStairs(int n) {
        if (n == 0)
            return 1; // can be seen as one way to be at the start

        if (n == 1)
            return 1;

        int[] dp = new int[n+1]; // all the steps including step 0
        dp[0] = 1;
        dp[1] = 1;

        for (int i = 2; i <= n; i++) {
            dp[i] = dp[i-1] + dp[i-2];
        }
        return dp[n];
    }
}