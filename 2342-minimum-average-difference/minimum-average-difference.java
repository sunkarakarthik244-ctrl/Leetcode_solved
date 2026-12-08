class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long[] pre=new long[n];
        long t_sum=0;
        long sum=0;
        for(int i=0;i<n;i++){
            pre[i]=sum+nums[i];
            sum=pre[i];
            t_sum+=nums[i];
        }
        long min=Long.MAX_VALUE;
        long ans=0;
        for(int i=0;i<n;i++){
            long val1=pre[i]/(i+1);
            long val2 = (i == n - 1) ? 0 : (t_sum - pre[i]) / (n - i - 1);
            long diff=Math.abs(val1-val2);
            if(diff<min){
                min=diff;
                ans=i;
            }
        }
        return (int) ans;
        
    }
}