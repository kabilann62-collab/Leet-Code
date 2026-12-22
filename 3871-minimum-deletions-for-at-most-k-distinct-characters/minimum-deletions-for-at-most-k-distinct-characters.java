class Solution {
    public int minDeletion(String s, int k) {
        char [] fre = new char[26];
        for(char c:s.toCharArray()){
            fre[c-'a']++;
        }
        Arrays.sort(fre);
        int d =0;
        for(int i=0;i<26-k;i++){
          d+=fre[i];
        }
       return d; 
    }
}