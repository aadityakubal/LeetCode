class Solution {
    public int triangleNumber(int[] nums) {
        Arrays.sort(nums);
        int combination = 0; //just like count
        
        for (int i = nums.length - 1; i > 1    ; i--) {
            int right = i - 1;
            int left = 0;

            while (left < right) {           
                int bigSide = nums [i];
                int smallSides = nums[left] + nums[right];
                if (smallSides > bigSide) {
                    combination += right - left;
                    right--;
                }
                else {
                    left++;
                }               
            }
        }
        return combination;
    }
}