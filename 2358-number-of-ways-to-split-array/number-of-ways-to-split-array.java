class Solution {
    public int waysToSplitArray(int[] nums) {
        int count =0;
        long sum1 =0;
        long sum2 = 0;
        int j =0;
        while(j<nums.length){
            sum2+=nums[j];
            j++;
        }
        for(int i=0;i<nums.length-1;i++){
             sum1 +=nums[i];
             sum2 -=nums[i];
            
            
            if(sum1>=sum2){
                count++;
        }
        
    }
    return count;
    }
}