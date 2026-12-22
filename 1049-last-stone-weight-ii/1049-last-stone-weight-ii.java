class Solution {
    public int lastStoneWeightII(int[] stones) {
        int totalSum = 0;
 
        // The total determines both complementary sums.
        for (int value : stones) {
            totalSum += value;
        }
 
        int n = stones.length;
 
        // Only sums through half can improve the balance.
        int halfSum = totalSum / 2;
 
        // Each cell stores the best reachable limited sum.
        int[][] dp = new int[n][halfSum + 1];
 
        // The first row uses the only available value.
        for (
            int target = 0;
            target <= halfSum;
            target++
        ) {
            // The first value must fit inside the target.
            if (stones[0] <= target) {
                dp[0][target] = stones[0];
            }
        }
 
        // Increasing rows provide every predecessor state.
        for (int index = 1; index < n; index++) {
            // Every target compares the same two choices.
            for (
                int target = 0;
                target <= halfSum;
                target++
            ) {
                // Skipping reads the unchanged target above.
                int notTake = dp[index - 1][target];
 
                int take = 0;
 
                // Taking is valid only within the target.
                if (stones[index] <= target) {
                    // Taking adds the best smaller table sum.
                    take = stones[index] + dp[
                        index - 1
                    ][target - stones[index]];
                }
 
                // The larger sum gives better balance.
                dp[index][target] = Math.max(
                    take,
                    notTake
                );
            }
        }
 
        // The final cell stores the closest lower sum.
        int bestSum = dp[n - 1][halfSum];
 
        // Unselected values form the complementary subset.
        int otherSum = totalSum - bestSum;
 
        // The absolute gap measures the partition balance.
        return Math.abs(otherSum - bestSum);
    }
}