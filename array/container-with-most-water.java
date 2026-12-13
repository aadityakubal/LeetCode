class Solution {
    public int maxArea(int[] height) {
        int maxarea = 0; //initial guess
        int l = 0;
        int r = height.length - 1;

        while (l < r) {
            int h = Math.min(height[l], height[r]);
            int w = r - l;
            int area = h * w;

            maxarea = Math.max(maxarea, area);

            if (height[l] <= height[r]) {
                l++;
            }
            else { //(height[l] >= height[r])
                r--;
            }
        }

        return maxarea;

    }
}