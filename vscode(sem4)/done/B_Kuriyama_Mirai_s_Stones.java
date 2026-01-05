import java.io.*;
import java.util.*;

public class B_Kuriyama_Mirai_s_Stones {

    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        StringBuilder sb = new StringBuilder();

        int n = fs.nextInt();
        long[] v = new long[n];

        for (int i = 0; i < n; i++) {
            v[i] = fs.nextLong();
        }
 
        long[] pref1 = new long[n + 1];
        for (int i = 1; i <= n; i++) {
            pref1[i] = pref1[i - 1] + v[i - 1];
        }
 
        long[] sorted = v.clone();
        Arrays.sort(sorted);

        long[] pref2 = new long[n + 1];
        for (int i = 1; i <= n; i++) {
            pref2[i] = pref2[i - 1] + sorted[i - 1];
        }

        int m = fs.nextInt();
        while (m-- > 0) {
            int type = fs.nextInt();
            int l = fs.nextInt();
            int r = fs.nextInt();

            if (type == 1) {
                sb.append(pref1[r] - pref1[l - 1]).append('\n');
            } else {
                sb.append(pref2[r] - pref2[l - 1]).append('\n');
            }
        }

        System.out.print(sb.toString());
    }
 
    static class FastScanner {
        private final byte[] buffer = new byte[1 << 16];
        private int ptr = 0, len = 0;
        private final InputStream in;

        FastScanner(InputStream in) {
            this.in = in;
        }

        int read() throws IOException {
            if (ptr >= len) {
                len = in.read(buffer);
                ptr = 0;
                if (len <= 0) return -1;
            }
            return buffer[ptr++];
        }

        int nextInt() throws IOException {
            int c, sign = 1, res = 0;
            do c = read(); while (c <= ' ');
            if (c == '-') {
                sign = -1;
                c = read();
            }
            while (c > ' ') {
                res = res * 10 + (c - '0');
                c = read();
            }
            return res * sign;
        }

        long nextLong() throws IOException {
            int c, sign = 1;
            long res = 0;
            do c = read(); while (c <= ' ');
            if (c == '-') {
                sign = -1;
                c = read();
            }
            while (c > ' ') {
                res = res * 10 + (c - '0');
                c = read();
            }
            return res * sign;
        }
    }
}
