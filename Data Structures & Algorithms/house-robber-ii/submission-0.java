class Solution {
    public int rob(int[] nums) {
        int n = nums.length;

        if (n == 1) return nums[0];

        return Math.max(
            solve(nums, 0, n - 2),
            solve(nums, 1, n - 1)
        );
    }

    public int solve(int[] nums, int start, int end) {
        int a = 0;
        int b = 0;

        for (int i = start; i <= end; i++) {
            int pick = a + nums[i];
            int skip = b;

            a = b;
            b = Math.max(pick, skip);
        }

        return b;
    }
}