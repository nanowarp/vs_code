import java.util.*;
public class MinimizingCoins {
    static final int INF=(int)1e9;
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        int x=in.nextInt();
        int[] coins=new int[n];
        for(int i=0;i<n;i++){
            coins[i]=in.nextInt();
        }
        int[] dp=new int[x+1];
        Arrays.fill(dp,INF);
        dp[0]=0;
        for(int i=1;i<=x;i++){
            for( int c:coins){
                if((i-c)>=0 && dp[i - c] != INF){
                    dp[i]=Math.min(dp[i], dp[i-c]+1);
                }
            }
        }
        System.out.println(dp[x]>=INF?-1:dp[x]);
    }  
}











// import java.util.*;

// public class MinimizingCoins {
//     static final int INF = Integer.MAX_VALUE;
//     static int[] coins;
//     static int[] dp;
//     static int n, x;

//     public static void main(String[] args) {
//         Scanner in = new Scanner(System.in);
//         n = in.nextInt();
//         x = in.nextInt();
        
//         coins = new int[n];
//         for(int i = 0; i < n; i++){
//             coins[i] = in.nextInt();
//         }
        
//         dp = new int[x + 1];
//         Arrays.fill(dp, -1);
        
//         int ans = solve(x);
        
//         System.out.println(ans >= INF ? -1 : ans);
//     }

//     static int solve(int a){
//         if(a == 0) return 0;
//         if(a < 0) return INF;
//         if(dp[a] != -1) return dp[a];
        
//         int min = INF;
//         for(int c : coins){
//             int res = solve(a - c);
//             if(res != INF){
//                 min = Math.min(min, res + 1);
//             }
//         }
//         return dp[a] = min;
//     }
// }
