class Solution {
    public boolean stoneGame(int[] piles) {
        int leftsum =0;
        int rightsum =0;
        int l =0,r = piles.length-1;
        int count = 0;
        for(int i=0;i<piles.length;i++){
           
           if(i%2==0){
            leftsum+=piles[i];
           }
           else
           {
            rightsum+=piles[i];
           }
        }
       return leftsum!=rightsum; 
    }
}