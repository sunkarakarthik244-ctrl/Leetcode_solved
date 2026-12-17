class Solution {
    public char repeatedCharacter(String s) {
        Set<Character> set=new HashSet<>();
        char ans=' ';
        for(char ch:s.toCharArray()){
            if(!set.contains(ch)){
                set.add(ch);
            }
            else{
                ans=ch;
                break;
            }
        }
        return ans;
        
        
    }
}