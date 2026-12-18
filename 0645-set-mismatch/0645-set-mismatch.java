class Solution {
    public int[] findErrorNums(int[] nums) {
        int n=nums.length;
        int[] fre=new int[n+1];
        for(int val:nums){
            fre[val]++;
        }
        int[] ans=new int[2];
        for(int i=1;i<=n;i++){
            if(fre[i]>1){
                ans[0]=i;
            }
            else if(fre[i]==0){
                ans[1]=i;
            }
        }
        return ans;
        
    }
}