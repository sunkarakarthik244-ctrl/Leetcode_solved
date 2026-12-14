class Solution {
    public boolean areNumbersAscending(String s) {
        String[] words=s.split(" ");
        int pre=0;
        for(String st:words){
            if(Character.isDigit(st.charAt(0))){
                int curr=Integer.parseInt(st);
                if(curr<=pre){
                    return false;
                }
                else{
                    pre=curr;
                }
            }
        }
        return true;
        
    }
}