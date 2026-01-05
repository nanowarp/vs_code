import java.io.*;
import java.util.*;

public class C_Little_Girl_and_Maximum_Sum {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);

        int n = fs.nextInt();
        int q = fs.nextInt();

        long[] a = new long[n];
        for (int i = 0; i < n; i++) {
            a[i] = fs.nextLong();
        }

        long[] freq = new long[n + 1];
 
        for (int i = 0; i < q; i++) {
            int l = fs.nextInt();
            int r = fs.nextInt();
            freq[l - 1]++;
            freq[r]--;
        }
 
        for (int i = 1; i < n; i++) {
            freq[i] += freq[i - 1];
        }
 
        Arrays.sort(a);
        Arrays.sort(freq, 0, n);

        long ans = 0;
        for (int i = 0; i < n; i++) {
            ans += a[i] * freq[i];
        }

        System.out.print(ans);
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
