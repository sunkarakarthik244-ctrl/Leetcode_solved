class Solution {
    public int waysToSplitArray(int[] nums) {
        int n=nums.length;
        long[] pre=new long[n];
        long sum=0;
        long t_sum=0;
        for(int i=0;i<n;i++){
            pre[i]=sum+nums[i];
            t_sum=t_sum+nums[i];
            sum=pre[i];
        }
        int count=0;
        for(int i=0;i<n-1;i++){
            if(pre[i]>=(t_sum-pre[i])){
                count++;
            }
        }
        return count;
        
    }
}