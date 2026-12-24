class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> s = new ArrayList<>();
        subs(res,s,nums,0);
        return res;
        
    }
    public static void subs(List<List<Integer>> res,List<Integer> temp,int[] nums,int st ){
     
     if(st==nums.length){
        res.add(new ArrayList<>(temp));
        return;
     }
     temp.add(nums[st]);
     subs(res,temp,nums,st+1);
     temp.remove(temp.size()-1);
     subs(res,temp,nums,st+1);
    }
}