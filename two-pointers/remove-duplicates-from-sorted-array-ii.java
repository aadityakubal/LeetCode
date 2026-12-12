class Solution {
    public int removeDuplicates(int[] nums) {
        int i =  0; //officer
        int k = 2; //resident 
        int j = 2; //cm

        while (j < nums.length) {
            if (nums[i] == nums[j]) {
                j++;
                continue;
            }
            nums[i + 2] = nums[j];
            i++;
            k++;
            j++;
        }

      return k;

    }
}