class Solution {
    public int numDecodings(String s) {
        if (s==null || s.length() == 0 || s.charAt(0) == '0') return 0;

        // upto i = dp[i-1] + 1 / dp[i-2] + 1
        int[] dp = new int[s.length()+1];
        dp[0] = 1;
        dp[1] = 1;
        for (int i=2; i<dp.length; i++){
            
            String curr = s.substring(i-1, i);
            int n1 = Integer.parseInt(curr);

            int a = 0;

            if (n1!=0) a = dp[i-1];

            int b = 0;
            if (i-2>=0){
                String prev2 = s.substring(i-2, i);
                int n2 = Integer.parseInt(prev2);
                if (n2>9 && n2<27){
                    b = dp[i-2];
                }
            }

           dp[i] = a + b;
        }

        return dp[dp.length-1];
    }
}
