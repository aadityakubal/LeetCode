class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int n = nums.length;
        int low = 0, high = 0, result = Integer.MAX_VALUE, Sum = 0;

        while (high < n) {
            Sum += nums[high];

            while (Sum >= target) {
                int length = high - low + 1;
                result = Math.min(result, length);
                Sum -= nums[low];
                low++;
            }

            high++;
        }
        return result == Integer.MAX_VALUE ? 0: result; //terminary operator
    }
}