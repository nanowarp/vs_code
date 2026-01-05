import java.io.*;
import java.util.*;

public class CountingTowers {

    static final long MOD = 1_000_000_007L;
    static final int MAXN = 1_000_000;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine());

        int[] queries = new int[t];
        int maxN = 0;

        for (int i = 0; i < t; i++) {
            queries[i] = Integer.parseInt(br.readLine());
            maxN = Math.max(maxN, queries[i]);
        }

        long[] dp1 = new long[maxN + 1];
        long[] dp2 = new long[maxN + 1];

        dp1[1] = 1;
        dp2[1] = 1;

        for (int i = 2; i <= maxN; i++) {
            dp1[i] = (dp1[i - 1] * 2 + dp2[i - 1]) % MOD;
            dp2[i] = (dp1[i - 1] + dp2[i - 1] * 4) % MOD;
        }

        StringBuilder sb = new StringBuilder();
        for (int n : queries) {
            long ans = (dp1[n] + dp2[n]) % MOD;
            sb.append(ans).append('\n');
        }

        System.out.print(sb.toString());
    }
}
