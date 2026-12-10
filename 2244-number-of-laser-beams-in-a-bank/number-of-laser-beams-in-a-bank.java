class Solution {
    public int numberOfBeams(String[] bank) {
        if(bank.length==1){
            return 0;
        }
        int a =0;
        int n=0,m=0;
        for(int i=0;i<bank.length;i++){
           
           int c =0;
           int d =0;
           while(d<bank[i].length()){
            char ch = bank[i].charAt(d);
              if(ch=='1'){
                c++;
              }
              d++;
           }
           if(c==0){
            continue;
           }
           else{
           m=c;
           a+=m*n;
           n=m;}
        }
       return a; 
    }
}