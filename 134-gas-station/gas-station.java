class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int gsum=0;
        int csum=0;
        for(int val:gas){
            gsum+=val;
        }
        for(int val:cost){
            csum+=val;
        }
        if(gsum<csum) return -1;
        int tank=0;
        int start=0;
        for(int i=0;i<gas.length;i++){
            int diff=gas[i]-cost[i];
            tank+=diff;
            if(tank<0){
                tank=0;
                start=i+1;
                continue;
            }
        }
        return start;
    }
}