class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = 0;
        int j = 0;
        int index = 0;

        int[] result =  new int[m + n];

        while (i < m && j < n) {
            if (nums1[i] <= nums2[j]) {
                result[index] = nums1[i];
                index++;
                i++;
            }
            else {
                result[index] = nums2[j];
                index++;
                j++;
            }
        }

        while (i < m) {
            result[index] = nums1[i];
            index++;
            i++;
        }

        while (j < n) {
            result[index] = nums2[j];
            index++;
            j++;
        }

        for (int k = 0; k < m + n; k++) {
            nums1[k] = result[k];
        }
    }
}