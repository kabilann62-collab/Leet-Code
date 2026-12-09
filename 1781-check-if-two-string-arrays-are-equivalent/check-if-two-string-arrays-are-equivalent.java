class Solution {
    public boolean arrayStringsAreEqual(String[] word1, String[] word2) {
        
        StringBuilder m1 = new StringBuilder();
        StringBuilder m2 = new StringBuilder();
        for(String c:word1){
            m1.append(c);
        }
        for(String c:word2){
            m2.append(c);
        }
        String a = m1.toString();
        String b = m2.toString();
        if(a.equals(b)){
            return true;
        }
        return false;
    }
    
}