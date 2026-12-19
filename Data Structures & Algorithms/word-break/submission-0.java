class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        int[] dp = new int[s.length()+1];
        for (int i=1; i<dp.length; i++){
            dp[i] = Integer.MAX_VALUE;
            String leni = s.substring(0,i);
            for (String w : wordDict){
                if (w.length() == i && w.equals(leni)){
                    dp[i] = i;
                }

                if (w.length()<i){
                    if (i-w.length() >=0 && dp[i-w.length()]!=Integer.MAX_VALUE && w.equals(s.substring(i-w.length(), i))){
                        dp[i] = dp[i-w.length()] + w.length();
                    }
                }
            }
        }

        if (dp[dp.length-1] != Integer.MAX_VALUE){
            return true;
        }else{
            return false;
        }
    }
}
