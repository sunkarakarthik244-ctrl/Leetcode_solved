class Solution {
    public int minElement(int[] nums) {
        int n=nums.length;
        int[] ans=new int[n];
        for(int i=0;i<n;i++){
            int sum=0;
            int temp=nums[i];
            while(temp>0){
                sum+=temp%10;
                temp/=10;
            }
            ans[i]=sum;
        }
        int min=Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            if(ans[i]<min){
                min=Math.min(min,ans[i]);
            }
        }
        return min;
    }
}