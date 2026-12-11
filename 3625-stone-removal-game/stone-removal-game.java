class Solution {
    public boolean canAliceWin(int n) {
        if (n<10){
            return false;
        }
        int count =0;
        int c =10;
        while(n>=c){
            n=n-c;
            count++;
            c--;
        }
        if(count%2!=0){
            return true;
        }
        return false;
    }
}