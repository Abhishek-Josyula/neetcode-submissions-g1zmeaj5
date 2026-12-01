class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        int[] costm = new int[n+1];
        // costm[0] = cost[0];
        // costm[1] = cost[1];
        for (int i=2; i<n+1; i++){
            costm[i] = Math.min(costm[i-1] + cost[i-1], costm[i-2] + cost[i-2]);
        }

        return costm[n];
    }
}
