class Solution {
    public int[] createTargetArray(int[] nums, int[] index) {
        List<Integer>l = new ArrayList<>();
        if(nums.length==1){
            return nums;
        }
        for(int i=0;i<nums.length;i++){
            int k = index[i];
            l.add(k,nums[i]);
            
            }
            
int[] ans = l.stream().mapToInt(Integer::intValue).toArray();
       return ans; 
    }
}