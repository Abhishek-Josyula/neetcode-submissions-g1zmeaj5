class Solution {
    public int countSubstrings(String s) {
        int length=0;
        int count=0;
        String max = "";
        for (int startp=0; startp<s.length(); startp++){
            int left=startp;
            int right=startp;
            int l = 0;
            while(left>=0 && right<s.length()){
                if (s.charAt(left)==s.charAt(right)){
                    l = right-left+1;
                    if (l>length){
                        length=l;
                        max = s.substring(left,right+1);
                    }
                    count++;
                    
                }else{
                    break;
                }

                left--;
                right++;
            }

            l=0;
            left=startp;
            right=startp+1;
            while(left>=0 && right<s.length()){
                if (s.charAt(left)==s.charAt(right)){
                    l = right-left+1;;
                    if (l>length){
                        length=l;
                        max = s.substring(left,right+1);
                    }
                    count++;
                    
                }else{
                    break;
                }

                left--;
                right++;
            }
        }
        return count;
    }
}
