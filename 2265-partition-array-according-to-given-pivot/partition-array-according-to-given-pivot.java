class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        int [] an = new int[nums.length];
        int k =0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]<pivot){
                an[k]=nums[i];
                k++;
            }
        }
        for(int i=0;i<nums.length;i++){
            if(nums[i]==pivot){
                an[k]=nums[i];
                k++;
            }
        }
        for(int i=0;i<nums.length;i++){
            if(nums[i]>pivot){
                an[k]=nums[i];
                k++;
            }
        }
        return an;
        
    }
}