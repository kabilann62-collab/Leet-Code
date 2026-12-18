class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int i =0,j=0;
        int c=0,x=Integer.MAX_VALUE;
        int sum=0;
        while(i<nums.length){
            
             sum+=nums[i];
             c++;
             while(sum>=target){
                x=Math.min(c,x);
                sum-=nums[j];
                j++;
                c--;     
             }
             
            i++; 
        }
        

        return x == Integer.MAX_VALUE ? 0 : x;
    }
}