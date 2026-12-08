class Solution {
    private int solve(int i, int j, List<List<Integer>> triangle,
                      int[][] dp, boolean[][] visited) {
        if (visited[i][j]) {
            return dp[i][j];
        }

        visited[i][j] = true;

        if (i == triangle.size() - 1) {
            return dp[i][j] = triangle.get(i).get(j);
        }

        int down = solve(i + 1, j, triangle, dp, visited);
        int diagonal = solve(i + 1, j + 1, triangle, dp, visited);

        return dp[i][j] = triangle.get(i).get(j) + Math.min(down, diagonal);
    }

    public int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();
        int[][] dp = new int[n][n];
        boolean[][] visited = new boolean[n][n];

        return solve(0, 0, triangle, dp, visited);
    }
}