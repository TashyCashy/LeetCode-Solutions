class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int minLength = Integer.MAX_VALUE, sum = 0, left = 0;

        for (int right = 0; right < nums.length; right++) {
            sum += nums[right];

            while (sum >= target) {
                minLength = Math.min(minLength, right-left+1);
                sum -= nums[left];
                left++;
            }
        } 

        if (minLength == Integer.MAX_VALUE)
            return 0;
        return minLength;
    }
}