class Solution {
    public boolean canAliceWin(int n) {
        int s=10;
        int t=0;
        while(n>=s){
            n-=s;
            s--;
            t++;
        }
        return t%2==1;
    }
}