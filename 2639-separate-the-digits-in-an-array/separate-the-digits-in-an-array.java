class Solution {
    public int[] separateDigits(int[] nums) {
        List<Integer>l = new ArrayList<>();
        int c =0;
        for(int i:nums){
            String s = String.valueOf(i);
            for(char ch:s.toCharArray()){
                l.add(ch-'0');
            }
        }
        int j=0;
        int []an = new int[l.size()];
        for(int i:l){
            an[j]=i;
            j++;
        }
       return  an;
    }
}