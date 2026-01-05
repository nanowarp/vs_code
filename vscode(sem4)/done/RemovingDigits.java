import java.io.*;

public class RemovingDigits {

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        int[] dp = new int[n + 1];
        dp[0] = 0;

        for (int i = 1; i <= n; i++) {
            dp[i] = Integer.MAX_VALUE;
            int x = i;

            while (x > 0) {
                int d = x % 10;
                x /= 10;
                if (d > 0) {
                    dp[i] = Math.min(dp[i], dp[i - d] + 1);
                }
            }
        }

        System.out.println(dp[n]);
    }
}
