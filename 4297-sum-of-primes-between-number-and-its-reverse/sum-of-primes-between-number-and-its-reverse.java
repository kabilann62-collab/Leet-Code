class Solution {
    public int sumOfPrimesInRange(int n) {
        int sum =0;
        String a = String.valueOf(n);
        StringBuilder st = new StringBuilder(a);
        st.reverse();
        int m = Integer.parseInt(st.toString());
        int min = Math.min(n,m);
        int max = Math.max(n,m);
        for(int i=min;i<=max;i++){
              int s= 1;
              if(i<=1){
                s=0;
              }
            for(int j= 2;j<i;j++){
                if(i%j==0){
                    s=0;
                    break;
                    
                }
            }
            if(s==1){
            sum+=i;
            }
        }
        return sum;
    }
}