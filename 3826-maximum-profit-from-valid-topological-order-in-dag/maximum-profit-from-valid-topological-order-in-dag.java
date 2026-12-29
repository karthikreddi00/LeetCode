
import java.util.*;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        // pre[i] stores all prerequisite nodes of node i
        int[] pre = new int[n];

        for (int[] e : edges) {
            pre[e[1]] |= (1 << e[0]);
        }

        // Total possible subsets of n nodes
        int total = 1 << n;

        // dp[mask] = maximum profit for processed nodes in mask
        int[] dp = new int[total];

        Arrays.fill(dp, -1);

        // Initially no nodes are processed
        dp[0] = 0;

        // Try every possible subset of processed nodes
        for (int mask = 0; mask < total; mask++) {

            // Skip unreachable states
            if (dp[mask] == -1) {
                continue;
            }

            // Next node will get this position
            int pos = Integer.bitCount(mask) + 1;

            // Try every node as the next node
            for (int node = 0; node < n; node++) {

                // Already processed
                if ((mask & (1 << node)) != 0) {
                    continue;
                }

                // All prerequisites must be processed
                if ((pre[node] & mask) != pre[node]) {
                    continue;
                }

                // Add this node to processed set
                int newMask = mask | (1 << node);

                // Calculate profit by placing node at pos
                int profit = dp[mask] + pos * score[node];

                // Keep the best profit for this subset
                dp[newMask] = Math.max(dp[newMask], profit);
            }
        }

        // All n nodes processed
        return dp[total - 1];
    }
}
