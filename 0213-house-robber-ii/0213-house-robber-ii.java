class Solution {
    public int rob(int[] nums) {
     int n = nums.length;
     if(n==1) return nums[0];
     return Math.max(solve(0,n-2,nums), solve(1,n-1,nums));

    }
    public int solve(int start,int end, int[] nums){
        int n =end-start+1;
        int[] dp=new int[n+1];
        dp[0]=0;
        dp[1]=nums[start];
        for(int i=2;i<=n;i++){
            int pick =nums[start+i-1]+dp[i-2];
            int skip=dp[i-1];
            dp[i]=Math.max(pick,skip);
        }
        return dp[n];


    }
}