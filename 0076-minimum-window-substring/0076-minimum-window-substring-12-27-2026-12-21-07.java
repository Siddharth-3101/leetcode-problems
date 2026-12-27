class Solution {
    public String minWindow(String s, String t) {
        int m=t.length();
        int n=s.length();
        if(m>n){
            return "";
        }
        if(m==n && s.equals(t)){
            return t;
        }
        int[] req=new int[128];
        int[] win=new int[128];
        for(char ch:t.toCharArray()){
            req[ch]++;
        }
        int l=0;
        int r=0;
        int formed=0;
        int minlength=Integer.MAX_VALUE;
        int startindex=0;
        while(r<n){
            char ch1=s.charAt(r);
            win[ch1]++;
            if(req[ch1] >0 && win[ch1]<=req[ch1]){
                formed++;
            }
            while(formed==m){
                int length=r-l+1;
                if(length<minlength){
                    minlength=length;
                    startindex=l;
                }
                char ch2=s.charAt(l);
                win[ch2]--;
                if(win[ch2]<req[ch2]){
                    formed--;
                }
                l++;
            }
            r++;
        }
        if(minlength==Integer.MAX_VALUE){
            return "";
        }
        String ans=s.substring(startindex,startindex+minlength);
        return ans;
    }
}