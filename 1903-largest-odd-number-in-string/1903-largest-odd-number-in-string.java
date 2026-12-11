class Solution {
    public String largestOddNumber(String num) {
        char[] ch=num.toCharArray();
        int n=num.length();
        int r=-1;
        for(int i=n-1;i>=0;i--){
            if((ch[i]-'0')%2!=0){
                r=i;
                break;
            }
        }
        if(r==-1){
            return "";
        }
        return num.substring(0,r+1);
    }
}