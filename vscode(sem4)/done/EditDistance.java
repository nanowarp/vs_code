import java.util.*;

public class EditDistance {
    static int minOperations(String s1, String s2) {
        int n=s1.length();
        int m=s2.length();
        int[][] dp=new int[n+1][m+1];
        for(int i=0;i<=n;i++) dp[i][0]=i;
        for(int j=0;j<=m;j++) dp[0][j]=j;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                if(s1.charAt(i-1)==s2.charAt(j-1))
                    dp[i][j]=dp[i-1][j-1];
                else 
                    dp[i][j]=1+Math.min(dp[i-1][j],Math.min(dp[i][j-1],dp[i-1][j-1]));
            }
        }
        return dp[n][m];
        
        // if(q==1) {
        //     return Math.max(n,m);
        // }
        // return q;
    }
    public static void main(String[] args) {
        Scanner in =new Scanner(System.in);
        String s1=in.nextLine();
        String s2=in.nextLine();
        int l=minOperations(s1,s2);
        System.out.println(l);


    }
}
