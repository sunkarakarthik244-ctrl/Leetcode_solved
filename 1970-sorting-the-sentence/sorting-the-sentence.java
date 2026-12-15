class Solution {
    public String sortSentence(String s) {
        String[] words=s.split(" ");
        int n=words.length;
        String[] ans=new String[n];
        for(int i=0;i<n;i++){
            int len=words[i].length();
            char ch=words[i].charAt(len-1);
            String st=String.valueOf(ch);
            int index=Integer.parseInt(st);
            ans[index-1]=words[i].substring(0,len-1);
        }
        //System.out.println(ans[1]);
        String result = String.join(" ", ans);
        return result;

        
    }
}