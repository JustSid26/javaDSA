package DynamicProgramming;
import java.util.*;
class TravellingSalesmanProblem{
    
    static int tsp(int cost[][]){
        int n = cost.length;
        int dp[][] = new int[1<<n][n];
        for(int i = 0; i < n; i++)
            Arrays.fill(dp[i], -1);

        return totalCost(1, 0, n, cost, dp);
    }

    static int totalCost(int mask, int pos, int n, int cost[][], int dp[][]){
        if(mask == (1<<n) -1)
            return cost[pos][0];
        if(dp[pos][mask] != -1)
            return dp[pos][mask];

        int answer = Integer.MAX_VALUE;
        for(int i = 0; i < n; i++){
            if((mask & (1<<i)) == 0)
                answer = Math.min(answer, cost[pos][i] + 
                        totalCost(mask | (1 << i), i, n, cost, dp));
        }
        System.out.printf("dp[%d][%s] = %d\n", pos, 
                String.format("%4s", Integer.toBinaryString(mask)).replace(' ', '0'), answer);
         return dp[mask][pos] = answer;
        
    }

    public static void main(String args[]){
        int cost[][] = {
            {0,10,15,20},
            {10, 0, 35, 25},
            {15,35, 0, 30},
            {20, 25, 30, 0}
        };
        int result = tsp(cost);
        System.out.println("Minimum Distance = " + result);
    }
}
