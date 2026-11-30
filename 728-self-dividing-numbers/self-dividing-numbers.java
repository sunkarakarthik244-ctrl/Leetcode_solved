class Solution {
    public List<Integer> selfDividingNumbers(int left, int right) {
        ArrayList<Integer> ls=new ArrayList<>();
        for(int i=left;i<=right;i++){
            int temp=i;
            while(temp>0){
                int digit=temp%10;
                if( digit!=0 && i%digit==0){
                    temp/=10;
                }
                else{
                    break;
                }
            }
            if(temp==0) ls.add(i);

        }
        return ls;
        
    }
}