class Solution {
    public int[] getConcatenation(int[] nums) {
        int n=nums.length;
        int[] ans=new int[2*n];
        // for(int i=0;i<2*n;i++){
        //     if(i>=n){
        //         ans[i]=nums[Math.abs(n-i)];
        //     }
        //     else ans[i]=nums[i];
        // }
        // return ans;
        for(int i=0;i<n;i++){
            ans[i]=nums[i];
        }
        int index=0;
        for(int i=n;i<2*n;i++){
            ans[i]=nums[index++];
        }
        return ans;
    }
}