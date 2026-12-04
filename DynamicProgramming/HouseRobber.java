package DynamicProgramming;
import java.util.*;
public class HouseRobber {

    public static int rob(int nums[]){
        int n = nums.length;
        if(n == 1) return nums[0];
        int[] dp = new int[n];
        dp[0] = nums[0];
        dp[1] = Math.max(nums[1], nums[0]);
        for(int i = 2; i < n; i++){
            dp[i] = Math.max(dp[i-1], nums[i] + dp[i-2]);
        }
        return dp[n-1];
    }
    public static void main(String args[]){
        int nums[] = {2,7,9,3,1};
        System.out.println("Max profit = " + rob(nums));
    }
}
