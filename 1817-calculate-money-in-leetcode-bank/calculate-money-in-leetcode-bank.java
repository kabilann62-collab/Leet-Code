class Solution {
    public int totalMoney(int n) {
        int sum =0;
        int count = n/7;
        int c = n%7;
        
        for(int j=0;j<count;j++){
            int i =1;
        while(i<=7){
          sum+=i+j;
          i++;
        }
        }
        int d =1;
        while(d<=c){
            sum+=d+count;
            d++;
        }
     return sum;   
    }
}