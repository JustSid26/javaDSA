package DynamicProgramming;

public class subsetSum {
    public static void isSubset(int  nums[], int sum){
        int n = nums.length;
        boolean dp[][] = new boolean[n+1][sum+1];
        for(int i  =0; i <= n; i++){
            dp[i][0] = true;
        }

        for(int i =1; i <= n; i++){
            for(int j = 1; j <= sum; j++){
                
                if(j < nums[i-1])
                    dp[i][j] = dp[i-1][j];
                else
                    dp[i][j] = dp[i-1][j] || dp[i-1][j - nums[i-1]];
            }
        }

        if(!dp[n][sum]){
            System.out.println("No subset exists");
            return;
        }

        System.out.println("Subset:");
        int i = n;
        int j = sum;
        while(i>0 && j >0){
            if(dp[i-1][j]) 
                i--;
            else{
                System.out.println(nums[i-1]+ " ");
                j -= nums[i-1];
                i--;
            }
        }
    }
    public static void main(String args[]){
        int nums[] = {1, 3, 17, 4, 5, 18, 20};
        int sum = 12;
        isSubset(nums, sum);
    }
}
