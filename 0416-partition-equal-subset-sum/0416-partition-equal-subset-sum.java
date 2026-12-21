class Solution {
    public boolean solve(int n,int[] nums, int s, int[][] dp){
        if(s == 0)return true;
        if(n == 0)return nums[0] == s;
        if(dp[n][s] != -1) return dp[n][s] == 1;
        boolean notTaken = solve(n-1,nums,s,dp);
        boolean taken = false;
        if(nums[n] < s){
            taken = solve(n-1,nums,s-nums[n],dp);
        }
        dp[n][s] = taken || notTaken?1:0;
        return dp[n][s] == 1;
    }
    public boolean canPartition(int[] nums) {
        int n = nums.length;
        int sum = 0;
        for(int i = 0; i < n; i++)
            sum += nums[i];
        if(sum % 2 != 0)return false;
        int s = sum/2;
        int[][] dp = new int[n][s+1];
        for(int[] row : dp)
            Arrays.fill(row, -1);
        return solve(n-1,nums,s,dp);
    }
}