class Solution {
    public int[] numberGame(int[] nums) {
        int[] an = new int[nums.length];
        
        Arrays.sort(nums);
        for(int i=1;i<nums.length;i++){
            int t = nums[i];
            nums[i]=nums[i-1];
            nums[i-1]=t;
            i++;
        }

      return nums;  
    }
}