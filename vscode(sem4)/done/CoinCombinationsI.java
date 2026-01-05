import java.io.*;
import java.util.*;

public class CoinCombinationsI {

    static final int MOD = 1_000_000_007;

    static class FastReader {
        private final byte[] buffer = new byte[1 << 16];
        private int ptr = 0, len = 0;
        private final InputStream in = System.in;

        private int readByte() throws IOException {
            if (ptr >= len) {
                len = in.read(buffer);
                ptr = 0;
                if (len <= 0) return -1;
            }
            return buffer[ptr++];
        }

        int nextInt() throws IOException {
            int c;
            while ((c = readByte()) <= ' ') ;
            int val = 0;
            while (c > ' ') {
                val = val * 10 + (c - '0');
                c = readByte();
            }
            return val;
        }
    }

    public static void main(String[] args) throws Exception {
        FastReader fr = new FastReader();

        int n = fr.nextInt();
        int x = fr.nextInt();

        int[] coins = new int[n];
        for (int i = 0; i < n; i++) coins[i] = fr.nextInt();

        int[] dp = new int[x + 1];
        dp[0] = 1;

        for (int sum = 1; sum <= x; sum++) {
            for (int coin : coins) {
                if (sum - coin >= 0) {
                    dp[sum] = (dp[sum] + dp[sum - coin]) % MOD;
                }
            }
        }

        System.out.println(dp[x]);
    }
}
