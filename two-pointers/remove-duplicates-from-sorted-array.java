class Solution {
    public int removeDuplicates(int[] nums) {
        int officer = 0;
        int resident = 1;
        int cm = 1;

        while (cm < nums.length) {
            if (nums[cm] == nums[cm - 1]){
                cm++;
                continue; //here continue means we have found duplicate element. So DON'T run the statements below the 'if'. Skip them and start the next loop iteration
            }
            // unique condition!

            nums[officer + 1] = nums[cm];
            officer++;
            resident++;
            cm++;
        }
        return resident;
    }
}