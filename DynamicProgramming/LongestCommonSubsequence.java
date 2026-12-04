package DynamicProgramming;
import java.util.*;

class LongestCommonSubsequence{
    public static int returnLongest(String text1, String text2){
        int m = text1.length();
        int n = text2.length();
        int dp[][] = new int[m+1][n+1];
        for(int i = 1; i <= m; i++){
            for(int j = 1; j<= n; j++){
                if(text1.charAt(i-1) == text2.charAt(j-1))
                    dp[i][j] = 1 + dp[i-1][j-1];
                else
                    dp[i][j] = Math.max(dp[i][j-1], dp[i-1][j]);
            }
        }
        return dp[m][n];
    }

    // public static int LCS(String text1, String text2){
    //     char s1[] = text1.toCharArray();
    //     char s2[] = text2.toCharArray();

    //     int m = s1.length;
    //     int n = s2.length;
    //     int dp[][] = new int[m][n];
        
    // }
    public static void main(String args []){
        
    }
}