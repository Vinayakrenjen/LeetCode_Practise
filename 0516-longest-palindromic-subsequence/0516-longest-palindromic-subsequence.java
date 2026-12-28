class Solution {
    public int solve(int i, int j, String s, String rev,int[][] dp){
        if(i < 0 || j < 0)return 0;
        if(dp[i][j] != -1)return dp[i][j];
        if(s.charAt(i) == rev.charAt(j))return dp[i][j] = 1 + solve(i-1,j-1,s,rev,dp);
        else return dp[i][j] = Integer.max(solve(i-1,j,s,rev,dp),solve(i,j-1,s,rev,dp));
    }
    public int longestPalindromeSubseq(String s) {
        int n = s.length();
        int[][] dp = new int[n][n];
        for(int[] rows:dp)
            Arrays.fill(rows,-1);
        char[] arr = s.toCharArray();
        int left = 0, right = arr.length-1;
        while(left<right){
            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
        String rev = new String(arr);
        return solve(n-1,n-1,s,rev,dp);
    }
}