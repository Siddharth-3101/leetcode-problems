class Solution {
    public int maxProduct(int[] nums) {
        int n=nums.length;
        int maxprod=nums[0];
        int minprod=nums[0];
        int res=nums[0];
        for(int i=1;i<n;i++){
            int ne=nums[i];
            int nprod=nums[i]*minprod;
            int xprod=nums[i]*maxprod;
            maxprod=Math.max(ne,Math.max(nprod,xprod));
            minprod=Math.min(ne,Math.min(nprod,xprod));
            res=Math.max(res,maxprod);
        }
        
        return res;
    }
}