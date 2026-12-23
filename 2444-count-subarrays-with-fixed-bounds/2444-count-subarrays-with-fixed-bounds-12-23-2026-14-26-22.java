class Solution {
    public long countSubarrays(int[] nums, int minK, int maxK) {
        long res=0;
        Deque<Integer> min=new ArrayDeque<>();
        Deque<Integer> max=new ArrayDeque<>();
        int left=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            if(nums[i]<minK||nums[i]>maxK){
                min.clear();
                max.clear();
                left=i+1;
                continue;
            }
            while(!min.isEmpty() && nums[min.peekLast()]>=nums[i]){
                min.pollLast();
            }
            min.offerLast(i);
            while(!max.isEmpty() && nums[max.peekLast()]<=nums[i]){
                max.pollLast();
            }
            max.offerLast(i);
            if(nums[max.peekFirst()]==maxK && nums[min.peekFirst()]==minK){
                res+=Math.min(min.peekFirst(),max.peekFirst())-left+1;
            }
        }
        return res;
    }
}