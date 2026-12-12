class Solution {
    public boolean containsDuplicate(int[] nums) {
        // [1 2 3 1] -> true
        // [1 2 3 4] -> false
        Arrays.sort(nums);

        for (int i = 0; i < nums.length - 1; i++){
            if (nums[i] == nums[i + 1]) {
                return true;
            }
        }

        return false;
    }
}