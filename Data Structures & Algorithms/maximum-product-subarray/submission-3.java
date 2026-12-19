class Solution {
    public int maxProduct(int[] nums) {
        // 0- max possitive till i
        // 1- max negative till i
        int dp[][] = new int[nums.length+1][2];
        dp[0][0] = 1;
        dp[0][1] = 1;

        int max = Integer.MIN_VALUE;;

        for (int i=1; i<dp.length; i++){
            dp[i][0] = nums[i-1];
            dp[i][1] = nums[i-1];


            dp[i][0] = Math.max(dp[i][0], Math.max(dp[i-1][0]*nums[i-1], dp[i-1][1]*nums[i-1]));
            dp[i][1] = Math.min(dp[i][1], Math.min(dp[i-1][1]*nums[i-1], dp[i-1][0]*nums[i-1]));
            max = Math.max(max, dp[i][0]);
        }

        return max;
    }
}
