class Solution {
    public int solve(int i,int[] arr, int sum, int[][] dp){
        if(i == 0){
            if(sum == 0 && arr[0] == 0)return 2;
            if(sum == 0 || sum == arr[0])return 1;
            return 0;
        }
        if(dp[i][sum] != -1)return dp[i][sum];
        int notpick = solve(i-1,arr,sum,dp);
        int pick = 0;
        if(arr[i] <= sum)pick = solve(i-1,arr,sum-arr[i],dp);
        return dp[i][sum] = pick+notpick;
    }
    public int findTargetSumWays(int[] nums, int target) {
        int n = nums.length;
        int sum = 0;
        for(int num:nums)
            sum += num;
        if((sum - target) < 0 || (sum - target)%2 != 0)return 0;
        int[][] dp = new int[n][(sum-target)/2+1];
        for(int[] rows : dp)
            Arrays.fill(rows,-1);
        return solve(n-1,nums,(sum-target)/2,dp);
    }
}