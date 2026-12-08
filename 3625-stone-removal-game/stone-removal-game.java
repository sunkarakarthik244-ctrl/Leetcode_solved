class Solution {
    public boolean canAliceWin(int n) {
        int stonesRemove=10;
        boolean aliceTurn=true;
        while(n>=stonesRemove){
            n-=stonesRemove;
            stonesRemove--;
            aliceTurn=!aliceTurn;
        }
        return !aliceTurn;
        
    }
}