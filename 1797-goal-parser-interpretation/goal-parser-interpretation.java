class Solution {
    public String interpret(String command) {
        StringBuilder st = new StringBuilder();
        if(command.length()==1){
            return "G";
        }
        for(int i=0;i<command.length()-1;i++){
            char c = command.charAt(i);
            char ch = command.charAt(i+1);
            if(ch=='G'&&i+1==command.length()-1){
                st.append(ch);
            }
            if(c=='G'){
                st.append(c);
            }
             if(c=='('&&ch==')'){
                st.append("o");
            
            }
            if(c=='('&&ch=='a')
            {
                st.append("al");
            }
        }
       return st.toString(); 
    }
}