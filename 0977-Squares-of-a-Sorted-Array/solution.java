class Solution {
    public int[] sortedSquares(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];

        for(int i = 0; i < n; i++){
            result[i] = nums[i] * nums[i];
        }

        Arrays.sort(result);
        
        return result;

        // int n = nums.length;
        // int l = 0,
        //     r = nums.length - 1;

        // int[] result = new int[n];

        // for(int i * n - 1; i >= 0; i--){
        //     int val;

        //     if()
        // }
    }
}