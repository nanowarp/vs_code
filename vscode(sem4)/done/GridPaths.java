// import java.util.*;

// public class GridPaths {
//     static final int MOD = 1000000007;
//     static long[][] dp;
//     static char[][] grid;
//     static int n;

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         n = sc.nextInt();
//         grid = new char[n][n];
//         dp = new long[n][n];

//         for(int i = 0; i < n; i++){
//             grid[i] = sc.next().toCharArray();
//             Arrays.fill(dp[i], -1);  
//         }
//         System.out.println(solve(n-1, n-1));
//     }
 
//     static long solve(int i, int j) { 
//         if(i < 0 || j < 0) return 0;
//         if(grid[i][j] == '*') return 0;
//         if(i == 0 && j == 0) return 1;
//         if(dp[i][j] != -1) return dp[i][j];
//         long ways = (solve(i-1, j) + solve(i, j-1)) % MOD;
//         dp[i][j] = ways;
//         return ways;
//     }
// }


import java.util.*;

public class GridPaths {
    static final int MOD = 1000000007;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        char[][] grid = new char[n][n];
        long[][] dp = new long[n][n];

        for(int i = 0; i < n; i++){
            grid[i] = sc.next().toCharArray();
        }

        if(grid[0][0] == '.') dp[0][0] = 1;

        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                if(grid[i][j] == '*') {
                    dp[i][j] = 0;
                    continue;
                }
                if(i > 0) dp[i][j] = (dp[i][j] + dp[i-1][j]) % MOD;
                if(j > 0) dp[i][j] = (dp[i][j] + dp[i][j-1]) % MOD;
            }
        }

        System.out.println(dp[n-1][n-1]);
    }
}
