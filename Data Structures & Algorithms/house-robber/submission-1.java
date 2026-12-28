class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if(n==1) return nums[0];
        int a=nums[0];
        int b=Math.max(a, nums[1]);
        for(int i=2; i<n; i++){
            int pick = a+nums[i];
            int skip = b;
            a=b;
            b=Math.max(pick, skip);
        }
        return b;
    }
}
