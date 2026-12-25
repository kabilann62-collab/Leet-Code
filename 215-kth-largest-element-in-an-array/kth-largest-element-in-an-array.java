class Solution {
    public int findKthLargest(int[] nums, int k) {
        nums = mer(nums);
        return nums[nums.length-k]; 
    }
    public static int[] mer(int[] a){
        if(a.length<2){
            return a;
        }
        int m = a.length/2;
        int [] l = mer(Arrays.copyOfRange(a,0,m));
        int [] r = mer(Arrays.copyOfRange(a,m,a.length));
        return merge(l,r);
    }
    public static int[] merge(int []l,int []r){
        int i=0,j=0,k=0;
        int [] ans = new int[l.length+r.length];
        while(i<l.length&&j<r.length){
            if(l[i]<r[j]){
                ans[k++] = l[i++]; 
            }
            else
            {
                ans[k++] = r[j++];
            }
        }
        while(i<l.length){
            ans[k++] = l[i++];
        }
        while(j<r.length){
            ans[k++] = r[j++];
        }
        return ans;
    }
}