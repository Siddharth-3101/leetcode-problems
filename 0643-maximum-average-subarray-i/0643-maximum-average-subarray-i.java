class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int n=nums.length;
        int left=0;
        int right=k-1;
        double avg=0;
        int maxsum=0;
        int sum=0;
        for(int i=0;i<k;i++){
            sum+=nums[i];
        }
        maxsum=sum;
        while(right<n-1){
            sum-=nums[left];
            left++;
            right++;
            sum+=nums[right];
            maxsum=Math.max(maxsum,sum);
        }
        avg=(double) maxsum/k;
        return avg;
    }
}