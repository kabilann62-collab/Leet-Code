class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        int count =0;
        int i=0,j=0,m=1;
        while(i<nums.length)
        {
            j=i;
            m=1;
            while(j<nums.length){
                m*=nums[j];
                if(m>=k){
                    break;
                }
                else{
                count++;
                }
                j++;
            }
            i++;
        }
        return count;
    }
}