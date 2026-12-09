class Solution {
    public int[] getSneakyNumbers(int[] nums) {
        HashMap<Integer,Integer> m = new HashMap<>();
        for(int i:nums){
            m.put(i,m.getOrDefault(i,0)+1);
        }
        int []a = new int[2];
        int j=0;
        for(Map.Entry<Integer,Integer>e : m.entrySet())
        {
            if(e.getValue()==2){
                a[j]=e.getKey();
                j++;
            }
        }
      return a;  
    }
}