class Solution {
    public int trap(int[] height) {
        int left = 0;
        int right = height.length - 1;

        int water = 0;
        int leftMAX = height[left];
        int rightMAX = height[right];

        while (left < right) {
            if (leftMAX < rightMAX) {
                left++;
                leftMAX = Math.max(leftMAX, height[left]);
                water += leftMAX - height[left];
            }
            else { //(leftMAX > rightMAX)
                right--;
                rightMAX = Math.max(rightMAX, height[right]);
                water += rightMAX - height[right];
            }
        }

        return water;

    }
}