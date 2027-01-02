class Solution {
    public boolean isSubstringPresent(String s) {
        for(int i=0;i<s.length()-1;i++){
            StringBuilder sb=new StringBuilder(s.substring(i,i+2));
            if(s.contains(sb) && s.contains(sb.reverse())){
                return true;
            }
            
        }
        return false;
        
    }
}