class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> map = new LinkedHashMap<>();
        for(String a:arr){
            map.put(a,map.getOrDefault(a,0)+1);
        }
        int count =0;
        for(Map.Entry<String,Integer> e:map.entrySet()){
            if(e.getValue()==1){
                count++;
                if(count==k){
                    return e.getKey();
                }
            }
        }
      return "";  
    }
}