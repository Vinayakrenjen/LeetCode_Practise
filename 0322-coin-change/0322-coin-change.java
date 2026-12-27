class Solution {
    public int solve(int i, int a, int[] coins, int[][] dp){
        if(i == 0){
            if(a % coins[i] == 0)return a/coins[i];
            else return (int)1e9;
        }
        if(dp[i][a] != -1)return dp[i][a];
        int notpick = 0 + solve(i-1,a,coins,dp);
        int pick = (int)1e9;
        if(coins[i] <= a)pick = 1 + solve(i,a-coins[i],coins,dp);
        return dp[i][a] = Integer.min(pick,notpick);
    }
    public int coinChange(int[] coins, int amount) {
        int n = coins.length;
        int[][] dp = new int[n][amount+1];
        for(int[] rows:dp)
            Arrays.fill(rows,-1);
        int ans = solve(n-1,amount,coins,dp);
        if(ans == (int)1e9)return -1;
        else return ans;
    }
}