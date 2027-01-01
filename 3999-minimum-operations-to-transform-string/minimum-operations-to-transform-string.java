class Solution {
    public int minOperations(String s) {
        int max=0;
        for(char ch:s.toCharArray()){
            if(ch=='a') continue;
            int diff=26-(ch-'a');
            if(max<diff){
                max=diff;
            }
        }        
        return max;
    }
}