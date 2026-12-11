class Solution {
    public int countSymmetricIntegers(int low, int high) {
        int count=0;
        
        
        for(int i =low;i<=high;i++){
            int t = i;
            int tr = i;
            int c=0;
            int sum1 =0;
            int sum2 =0;
            while(t>0){
               t/=10;
               c++;
            }
            if(c%2==0){
                int j =0;
                while(j<c/2){
                    sum1+=tr%10;
                    tr/=10;
                    j++;
                }
                while(j>=c/2&&j<c){
                    sum2+=tr%10;
                    tr/=10;
                    j++;
                }
                if(sum1==sum2){
                    count++;
                }
            }

        }
        return count;
    }
}