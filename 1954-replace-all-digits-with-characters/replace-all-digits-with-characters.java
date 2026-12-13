class Solution {
    public String replaceDigits(String s) {
        StringBuilder st = new StringBuilder();
        st.append(s.charAt(0));
        for(int i=1;i<s.length();i++){
            char c = s.charAt(i);
            if(!Character.isLetter(c)){
                int n = c-'0';
                char ch = (char)(s.charAt(i-1)+n);
                st.append(ch);
            }
            else{
                st.append(c);
            }
        }
        return st.toString();
    }
}