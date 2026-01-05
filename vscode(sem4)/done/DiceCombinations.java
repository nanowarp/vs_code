import java.util.*;

public class DiceCombinations {
    static final int mod=1000000007;
    public static void main(String[] args) {
        Scanner in =new Scanner(System.in);
        int n=in.nextInt();
        int[] dp=new int[n+1];
        dp[0]=1;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=6 & j<=i;j++){
                dp[i]=(dp[i]+dp[i-j])%mod;
            }
        }
        System.out.println(dp[n]);
    }
}
