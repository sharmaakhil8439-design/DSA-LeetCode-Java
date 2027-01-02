class Solution {
    public boolean canPartition(int[] nums) {
        int sum = 0;
        for (int i = 0; i < nums.length; i++) {
            sum = sum + nums[i];
        }
        if (sum % 2 != 0) {
            return false;
        }
        boolean[][] t = new boolean[nums.length + 1][sum + 1];

        return solve(nums, sum / 2, t);

    }

    static boolean solve(int nums[], int sum, boolean[][] t) {
        int n = nums.length;
        for (int i = 0; i <= n; i++) {
            t[i][0] = true;
        }

        for (int j = 1; j <= sum; j++) {
            t[0][j] = false;
        }
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= sum; j++) {
                if (nums[i - 1] <= j) {
                    boolean pick = t[i - 1][j - nums[i - 1]];
                    boolean notPick = t[i - 1][j];

                    t[i][j] = pick || notPick;
                }

                else {
                    t[i][j] = t[i - 1][j];
                }
            }
        }
        return t[n][sum];
    }
}