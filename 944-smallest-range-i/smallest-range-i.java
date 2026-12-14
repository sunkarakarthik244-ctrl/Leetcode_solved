class Solution {
    public int smallestRangeI(int[] nums, int k) {
        Arrays.sort(nums);
        int min=nums[0];
        int max=nums[nums.length-1];
        int ans1=min+k;
        int ans2=max-k;
        if(ans2-ans1<0) return 0;
        return ans2-ans1;
        
        
    }
}