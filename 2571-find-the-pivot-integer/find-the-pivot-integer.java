class Solution {
    public int pivotInteger(int n) {
        if(n==1){
            return 1;
        }
        int x =n;
        int j =0;
        for(int i=x;i>0;i--){
            int sum1 =0;
            int sum2 =0;
             j =1;
            while(j<=i){
                sum1+=j;
                j++;
            }
            j=i;
            while(j<=n){
                sum2+=j;
                j++;
            }
            if(sum1==sum2){
                return i;
                
            }
        }
       return -1; 
    }
}