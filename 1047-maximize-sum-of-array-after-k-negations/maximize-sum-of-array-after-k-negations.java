class Solution {
    public int largestSumAfterKNegations(int[] nums, int k) {
        int sum =0;
        Arrays.sort(nums);
        for(int i=0;i<nums.length;i++){
            if(k==0||nums[i]>=0){
                break;
            }
            nums[i]=-1*nums[i];
            k--;
            if(k<=0){
                break;
            }
            
        }
        Arrays.sort(nums);
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
        }
        if(k%2!=0){
            sum-=2*nums[0];
        }
        return sum;
    }
}