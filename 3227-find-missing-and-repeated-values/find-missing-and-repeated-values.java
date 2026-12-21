class Solution {
    public int[] findMissingAndRepeatedValues(int[][] grid) {
        int [] ans = new int[2];
        int n = grid.length;
        HashMap<Integer,Integer> map = new HashMap<>();
        List<Integer> l = new ArrayList<>();
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid.length;j++){
                l.add(grid[i][j]);
                map.put(grid[i][j],map.getOrDefault(grid[i][j],0)+1);
            }
        }
        
        for(int i =1;i<=n*n;i++){
            if(!l.contains(i)){
                ans[1]=i;
            }
        }
        for(Map.Entry<Integer,Integer> e: map.entrySet()){
            if(e.getValue()>1){
                ans[0] = e.getKey();
            }
        }
        return ans;
    }
}