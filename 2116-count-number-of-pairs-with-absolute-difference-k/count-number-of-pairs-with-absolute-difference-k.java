class Solution {
    public int countKDifference(int[] nums, int k) {
        int c=0;
        for(int i=0;i<nums.length;i++){
            int j =i;
            while(j<nums.length){
                if(Math.abs(nums[i]-nums[j])==k){
                    c++;
                }
                j++;
            }
        }
    return c;    
    }
}