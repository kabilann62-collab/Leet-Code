class Solution {
    public int countDistinctIntegers(int[] nums) {
       HashSet<Integer> set = new HashSet<>();
        for(int i=0;i<nums.length;i++){
            set.add(nums[i]);
            String a = String.valueOf(nums[i]);
            StringBuilder st = new StringBuilder(a);
            st.reverse();
            nums[i] = Integer.parseInt(st.toString());
        }
       
        for(int i:nums){
            set.add(i);
        }
        return set.size();
    }
}