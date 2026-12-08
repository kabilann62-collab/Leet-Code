class Solution {
    public int[] concatWithReverse(int[] nums) {
        int n = 2*nums.length;
        int [] ans = new int[n];
        for(int i=0;i<nums.length;i++){
            ans[i]= nums[i];
        }
        int j = n-1;
        for(int i = nums.length;i<n;i++){
            ans[i]=nums[j-nums.length];
            j--;

        }
       return ans; 
    }
}