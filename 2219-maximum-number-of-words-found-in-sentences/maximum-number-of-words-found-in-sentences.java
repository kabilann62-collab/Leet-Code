class Solution {
    public int mostWordsFound(String[] sentences) {
        int c =0;
        int m =0;
        for(int i=0;i<sentences.length;i++){
            c=0;
            int j=0;
            while(j<sentences[i].length()){
                if(sentences[i].charAt(j)==' '){
                    c++;
                }
                j++;
            }
            m = Math.max(m,c);
        }
     return m+1;   
    }
}