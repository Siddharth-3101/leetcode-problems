class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        if(n==0){
            return 0;
        }
        int c=prices[0];
        int nc=0;
        for(int i=0;i<n;i++){
            c=Math.min(c,prices[i]);
            nc=Math.max(nc,prices[i]-c);
        }
        return nc;
    }
}