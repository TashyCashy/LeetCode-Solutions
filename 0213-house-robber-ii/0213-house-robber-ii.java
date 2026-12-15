class Solution {
    public int rob(int[] nums) {
        int n = nums.length;

        if (n == 0)
            return 0;
        if (n == 1)
            return nums[0];
        // either never include the first house or never include the last house
        return Math.max(includeExclude(nums, 0, n-2), includeExclude(nums, 1, n-1));
    }

    private static int includeExclude(int[] nums, int start, int end) {
        int prev1 = 0, prev2 = 0;

        for (int i = start; i <= end; i++) {
            int current = Math.max(prev1, prev2 + nums[i]);
            prev2 = prev1;
            prev1 = current;
        }
        return prev1;
    }
}