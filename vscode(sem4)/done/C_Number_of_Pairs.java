import java.io.*;
import java.util.*;

public class C_Number_of_Pairs {

    static final byte[] buffer = new byte[1 << 16];
    static int ptr = 0, len = 0;

    static int read() throws IOException {
        if (ptr >= len) {
            len = System.in.read(buffer);
            ptr = 0;
            if (len <= 0) return -1;
        }
        return buffer[ptr++];
    }

    static int nextInt() throws IOException {
        int c, sgn = 1, res = 0;
        do c = read(); while (c <= ' ');
        if (c == '-') { sgn = -1; c = read(); }
        while (c > ' ') {
            res = res * 10 + (c - '0');
            c = read();
        }
        return res * sgn;
    }

    static long nextLong() throws IOException {
        int c, sgn = 1;
        long res = 0;
        do c = read(); while (c <= ' ');
        if (c == '-') { sgn = -1; c = read(); }
        while (c > ' ') {
            res = res * 10 + (c - '0');
            c = read();
        }
        return res * sgn;
    }

    static long countPairs(long[] a, long x) {
        int i = 0, j = a.length - 1;
        long cnt = 0;
        while (i < j) {
            if (a[i] + a[j] <= x) {
                cnt += j - i;
                i++;
            } else {
                j--;
            }
        }
        return cnt;
    }

    public static void main(String[] args) throws Exception {
        StringBuilder sb = new StringBuilder();
        int t = nextInt();

        while (t-- > 0) {
            int n = nextInt();
            long l = nextLong();
            long r = nextLong();

            long[] a = new long[n];
            for (int i = 0; i < n; i++) a[i] = nextLong();

            Arrays.sort(a);

            long ans = countPairs(a, r) - countPairs(a, l - 1);
            sb.append(ans).append('\n');
        }
        System.out.print(sb);
    }
}
