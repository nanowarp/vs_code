// import java.util.*;
// class C_Vacation {
//     static int N;
//     static int[][] arr;
//     static int[][] dp;
//     public static void main(String[] args) {
//         Scanner in = new Scanner(System.in);
//         N = in.nextInt();
//         arr = new int[N][3];
//         dp = new int[N][4]; 
//         for(int i = 0; i < N; i++){
//             for(int j = 0; j < 3; j++){
//                 arr[i][j] = in.nextInt();x
//             }
//         }
//         for(int i = 0; i < N; i++){
//             Arrays.fill(dp[i], -1);
//         }
//         System.out.println(solve(0, 3)); 
//         in.close();
//     }
//     static int solve(int i, int prev) {
//         if(i == N) return 0;
//         if(dp[i][prev] != -1) return dp[i][prev];
//         int best = 0;
//         for(int act = 0; act < 3; act++){
//             if(act != prev){
//                 best = Math.max(best,
//                         arr[i][act] + solve(i + 1, act)
//                 );
//             }
//         }

//         return dp[i][prev] = best;
//     }
// }

import java.util.*;

public class C_Vacation {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        
        int N = in.nextInt();
        int[][] arr = new int[N][3];
        
        for(int i = 0; i < N; i++){
            arr[i][0] = in.nextInt();  
            arr[i][1] = in.nextInt(); 
            arr[i][2] = in.nextInt();  
        }
        
        int[][] dp = new int[N][3];
         
        dp[0][0] = arr[0][0]; 
        dp[0][1] = arr[0][1];
        dp[0][2] = arr[0][2];
        
        for(int i = 1; i < N; i++) {
            dp[i][0] = arr[i][0] + Math.max(dp[i-1][1], dp[i-1][2]);  
            dp[i][1] = arr[i][1] + Math.max(dp[i-1][0], dp[i-1][2]);  
            dp[i][2] = arr[i][2] + Math.max(dp[i-1][0], dp[i-1][1]);  
        }
         
        int ans = Math.max(dp[N-1][0], Math.max(dp[N-1][1], dp[N-1][2]));
        System.out.println(ans);
        
        in.close();
    }
}
