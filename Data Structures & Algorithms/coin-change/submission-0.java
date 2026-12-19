class Solution {
    public int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount+1];

        for (int i=1; i<dp.length; i++){
            dp[i] = Integer.MAX_VALUE;
            for (int c : coins){
                if (i%c == 0) dp[i] = Math.min(dp[i], i/c);

                if (i-c>=0 && dp[i-c] != Integer.MAX_VALUE) dp[i] = Math.min(dp[i-c] + 1, dp[i]);

            }
        }

        if (dp[dp.length-1] == Integer.MAX_VALUE){
            return -1;
        }

        return dp[dp.length-1];
    }
}
