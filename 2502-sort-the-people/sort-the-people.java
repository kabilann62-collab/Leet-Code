class Solution {
    public String[] sortPeople(String[] names, int[] heights) {
        int i=0;
        HashMap<Integer,Integer> m = new HashMap<>();
        for(int k:heights){
           m.put(k,i);
           i++;
        }
        Arrays.sort(heights);
        String [] a = new String[names.length];
        int c=0;
        for(int j=a.length-1;j>=0;j--){
            a[c]=names[m.get(heights[j])];
            c++;
        }
        return a;
    }
}