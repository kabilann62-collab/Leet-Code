class Solution {
    public boolean isFascinating(int n) {
        StringBuilder a = new StringBuilder();
        a.append(n);
        a.append(n*2);
        a.append(n*3);
        if(a.length()!=9){
            return false;
        }
        int c =0;
        HashMap<Character,Integer> m = new HashMap<>();
        for(char ch :a.toString().toCharArray()){
            m.put(ch,m.getOrDefault(ch,0)+1);
        }
        for(Map.Entry<Character,Integer> e:m.entrySet()){
            if(e.getValue()>1){
                return false;
            }
            if(e.getKey()!='0'){
            c++;
            }
        }
        if(c!=9){
            return false;
        }
       return true; 
    }
}