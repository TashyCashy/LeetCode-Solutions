class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        int len = nums.length;
        List<List<Integer>> result = new ArrayList<>();

        for (int i = 0; i < len-2; i++) {
            if (i > 0 && nums[i] == nums[i-1])
                continue;

            if (nums[i] > 0)
                break;

            int fixedPos = nums[i];
            int left = i+1;
            int right = len-1;

            while (left < right) {
                int sum = nums[left] + nums[right];
                if (sum == -(fixedPos)) {
                    List<Integer> row = new ArrayList<>();
                    row.add(fixedPos);
                    row.add(nums[left]);
                    row.add(nums[right]);
                    result.add(row);

                    while (left < right && nums[left] == nums[left+1]) 
                        left++;

                    while (left < right && nums[right] == nums[right-1])
                        right--;

                    left++;
                    right--;
                }
                else if (sum < -fixedPos)
                    left++;
                else
                    right--;
            }
        }
        return result;
    }
}