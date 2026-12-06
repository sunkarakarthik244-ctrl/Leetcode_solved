class Solution {
    public int rearrangeCharacters(String s, String target) {
        HashMap<Character,Integer> t_map=new HashMap<>();
        for(char ch:target.toCharArray()){
            t_map.put(ch,t_map.getOrDefault(ch,0)+1);
        }
        HashMap<Character,Integer> s_map=new HashMap<>();
        for(char ch:s.toCharArray()){
            s_map.put(ch,s_map.getOrDefault(ch,0)+1);
        }
        int min=Integer.MAX_VALUE;
        for(char ch:target.toCharArray()){
            if(!s_map.containsKey(ch)) return 0;
            if(s_map.containsKey(ch)){
                int floor=s_map.get(ch)/t_map.get(ch);
                min=Math.min(min,floor);
            }
        }
        return min;
        
    }
}