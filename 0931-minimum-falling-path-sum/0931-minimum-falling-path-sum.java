class Solution {
    public int solve(int i,int j,int[][] matrix,int[][] dp, boolean[][] visited){
        if(j<0 || j>= matrix[0].length)
            return (int)1e8;
        if(i == 0)
            return matrix[i][j];
        if(visited[i][j] == true)
            return dp[i][j];
        visited[i][j] = true;
        int up = matrix[i][j] + solve(i-1,j,matrix,dp,visited);
        int left = matrix[i][j] + solve(i-1,j-1,matrix,dp,visited);
        int right = matrix[i][j] + solve(i-1,j+1,matrix,dp,visited);
        return dp[i][j] = Math.min(up,Math.min(left,right));

    }
    public int minFallingPathSum(int[][] matrix) {
        int n = matrix.length;
        int[][] dp = new int[n][n];
        boolean[][] visited = new boolean[n][n];
        int mini = (int)1e8;
        for(int i = 0; i<n;i++){
            mini = Math.min(mini,solve(n-1,i,matrix,dp,visited));
        }
        return mini;
    }
}