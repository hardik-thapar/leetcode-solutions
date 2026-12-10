class Solution {
    public int numberOfArithmeticSlices(int[] nums) {
        if(nums.length<3) return 0;
        int[] dp = new int[nums.length];
        for(int i=2; i<nums.length; i++){
            if(nums[i]-nums[i-1]==nums[i-1]-nums[i-2]){
                dp[i] = dp[i-1] + 1;
            }
        }
        int sum = 0;
        for(int x: dp) sum += x;
        return sum;
    }
}