
public class MinCostPlanner {
    public static void main(String[] args) {
        int[] cost = {10, 15, 20, 5, 8};
        int p = 2;
        System.out.println(minCost(cost, p));
    }

    public static int minCost(int[] cost, int p) {
        int n = cost.length;
        int[] dp = new int[n];

        dp[0] = cost[0];

        for (int i = 1; i < n; i++) {
            dp[i] = Integer.MAX_VALUE;

            for (int j = 1; j <= p; j++) {
                if (i - j >= 0) {
                    dp[i] = Math.min(dp[i], dp[i - j] + cost[i]);
                }
            }
        }

        return dp[n - 1];
    }
}
