class Solution {
    public String restoreString(String s, int[] indices) {
        StringBuilder st = new StringBuilder();
        for(int i = 0;i<s.length();i++){
            for(int j=0;j<s.length();j++){
                if(i==indices[j]){
                    st.append(s.charAt(j));
                }
            }
        }
      return st.toString();  
    }
}