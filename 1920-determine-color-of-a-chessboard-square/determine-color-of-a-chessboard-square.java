class Solution {
    public boolean squareIsWhite(String coordinates) {
        int n1 = (int)coordinates.charAt(0)-'a'+1;
        int n2 = coordinates.charAt(1)-'0';
        if(n1%2==0&&n2%2==0){
            return false;
        }
        if(n1%2!=0&&n2%2!=0){
            return false;
        }
      return true;  
    }
}