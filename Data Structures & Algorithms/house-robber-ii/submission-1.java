class Solution {
    public int rob(int[] nums) {
        
        if (nums.length==1) return nums[0];

        int[] arr1 = Arrays.copyOfRange(nums, 0, nums.length-1);
        int[] arr2 = Arrays.copyOfRange(nums, 1, nums.length);


        return Math.max(robdp(arr1), robdp(arr2));
    }

    public int robdp(int[]  nums){
        // 0-> robbed 1-> not robbed
        int[][] robbed = new int[nums.length][2];

        if (nums.length==0) return 0;
        if (nums.length==1) return nums[0];
        if (nums.length==2) return Math.max(nums[0], nums[1]);

        robbed[0][0] = nums[0];
        robbed[1][0] = nums[1];
        robbed[1][1] = robbed[0][0];

        for (int i=2; i<robbed.length; i++){
            robbed[i][0] = robbed[i-1][1] + nums[i];
            robbed[i][1] = Math.max(robbed[i-1][0], robbed[i-1][1]);
        }
        
        int n = robbed.length-1;
        return Math.max(robbed[n][0], robbed[n][1]);
    }
}
