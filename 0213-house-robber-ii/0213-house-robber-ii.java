import java.util.*;

class Solution {
    // Returns the cached best amount from start through index.
    private int solve(int index, int start, int[] nums, int[] dp) {
        // No house remains inside the active range.
        if (index < start) {
            return 0;
        }

        // Only the starting house remains inside the active range.
        if (index == start) {
            return nums[start];
        }

        // A completed state is reused to avoid repeated recursion.
        if (dp[index] != -1) {
            return dp[index];
        }

        // Skipping keeps the previous house available.
        int skip = solve(index - 1, start, nums, dp);

        // Taking earns the current amount.
        // A two-step jump avoids the adjacent house.
        int take = nums[index] + solve(index - 2, start, nums, dp);

        // The better valid choice is saved for future calls.
        dp[index] = Math.max(skip, take);
        return dp[index];
    }

    // Solves one range after the circle is split.
    // Chosen endpoints prevent a circular clash.
    private int robLinear(int start, int end, int[] nums) {
        int[] dp = new int[nums.length];
        Arrays.fill(dp, -1);
        return solve(end, start, nums, dp);
    }

    // Returns the maximum money obtainable from circular houses.
    public int rob(int[] nums) {
        int n = nums.length;

        // A single house has no circular adjacency conflict.
        if (n == 1) {
            return nums[0];
        }

        int excludeLast = robLinear(0, n - 2, nums);
        int excludeFirst = robLinear(1, n - 1, nums);
        return Math.max(excludeLast, excludeFirst);
    }
}

// Driver code
public class Main {
    public static void main(String[] args) {
        int[] nums = {2, 3, 2};
        Solution obj = new Solution();
        System.out.println(obj.rob(nums));
    }
}