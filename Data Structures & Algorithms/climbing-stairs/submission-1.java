class Solution {
    
    int[] memo;

    public int climbStairs(int n) {
        int a0 = 0;
        int a1 = 1;
        int a2 = 2;

        if (n==0) return a0;
        if (n==1) return a1;
        if (n==2) return a2;

        int ai = 0;
        for (int i=3; i<=n; i++){
            ai = a2 + a1;
            a1 = a2;
            a2 = ai;
        }
        return ai;
    }
}
