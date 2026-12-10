class Solution {
    public int subarraySum(int[] nums) {
        int sum =0;
        for(int i=0;i<nums.length;i++){
            int st = Math.max(0,i-nums[i]);
            while(st<=i){
                sum+=nums[st];
                st++;
            }
        }
      return sum;  
    }
}