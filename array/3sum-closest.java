class Solution {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int closest = nums[0] + nums[1] + nums[2]; //just a guess

        for (int i = 0; i < nums.length - 2; i++) {
            int l = i + 1;
            int r = nums.length - 1;

            while (l < r) {
                int sum = nums[i] + nums[l] + nums [r];

                if (Math.abs(sum - target) < Math.abs(closest - target)) {
                closest = sum;
                }

                if (sum == target) {
                return closest;
                }
                else if (sum < target) {
                l++;
                }
                else { //sum > target
                r--;
                }
            }  
        }

        return closest;

    }
}