class Solution {
    public int maxProduct(int[] nums) {
        int currMax = nums[0];
        int currMin = nums[0];
        int ans = nums[0];

        for (int i = 1; i < nums.length; i++) {
            int x = nums[i];

            int temp = currMax;

            currMax = Math.max(x,
                      Math.max(currMax * x, currMin * x));

            currMin = Math.min(x,
                      Math.min(temp * x, currMin * x));

            ans = Math.max(ans, currMax);
        }

        return ans;
    }
}