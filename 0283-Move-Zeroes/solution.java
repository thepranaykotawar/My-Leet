class Solution {
    public void moveZeroes(int[] nums) {
        int j =0;

        // T: O(n) , S: O(1)
        for(int i = 0; i < nums.length; i = i + 1){
            if(nums[i] != 0){
                nums[j] = nums[i];
                int temp = nums[i];
                nums[i] = 0;
                nums[j] = temp;
                j = j + 1;
            }
        }
    }
}