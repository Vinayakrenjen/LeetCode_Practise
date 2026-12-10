class Solution {
    public int solve(int i, int j1, int j2, int[][] grid, int[][][] dp){
        if(j1<0 || j1>grid[0].length-1 || j2<0 || j2>grid[0].length-1){
            return (int)-1e8;
        }
        if(i == grid.length-1){
            if(j1==j2) return grid[i][j1];
            else return grid[i][j1] + grid[i][j2];
        }
        if(dp[i][j1][j2] != -1) return dp[i][j1][j2];
        int maxi = (int)-1e8;
        for(int d1 = -1; d1 <= 1; d1++){
            for(int d2 = -1; d2 <= 1; d2++){
                int value = 0;
                if(j1==j2) value = grid[i][j1];
                else value = grid[i][j1] + grid[i][j2];
                value += solve(i+1, j1+d1,j2+d2,grid,dp);
                maxi = Math.max(maxi,value);
            }
        }
        return dp[i][j1][j2] = maxi;
    }
    public int cherryPickup(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int[][][] dp = new int[n][m][m];
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                Arrays.fill(dp[i][j],-1);
            }
        }
        return solve(0,0,m-1,grid,dp);
    }
}