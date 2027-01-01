class Solution {
    public int maxProduct(int[] nums) {
        int max = nums[0];
        int min = nums[0];
        int ans = nums[0];
        for (int i=1;i<nums.length;i++){
            int n = nums[i];
            int a = n*max;
            int b=n*min;
            max = Math.max(n, Math.max(a,b));
            min = Math.min(n, Math.min(a,b));
            ans = Math.max(ans, max);
            
        }
       return ans;
    }
}