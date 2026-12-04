package DynamicProgramming;
import java.util.*;
public class ZeroOneKnapSack {

    static int maxProfit(int weights[], int values[], int capacity){
        if(capacity  == 0) return 0;
        int dp[] = new int[capacity+1];
        for(int i = 0; i < values.length; i++){
            for(int c = capacity; c >= weights[i]; --c){
                dp[c] = Math.max(dp[c], dp[c - weights[i]] + values[i]);
            }
        }
        for(int i = 0; i< capacity+1; i++){
            System.out.println(i+" -> "+dp[i]);
        }
        return dp[capacity];
        
    }

    public static void main(String args[]){
        int values[] = {6,8,3};
        int capacity = 4;
        int weights[] = {2,3,1};
        int profit = maxProfit(weights, values, capacity);
        System.out.println("max profit -> " + profit);
    }
}
