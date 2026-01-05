import java.io.*;
import java.util.*;

public class ArrayDivision {

    static class FastScanner {
        private final byte[] buffer = new byte[1 << 16];
        private int ptr = 0, len = 0;
        private final InputStream in = System.in;

        int read() throws IOException {
            if (ptr >= len) {
                len = in.read(buffer);
                ptr = 0;
                if (len <= 0) return -1;
            }
            return buffer[ptr++];
        }

        long nextLong() throws IOException {
            int c;
            do {
                c = read();
            } while (c <= ' ');
            long val = 0;
            while (c > ' ') {
                val = val * 10 + (c - '0');
                c = read();
            }
            return val;
        }
    }

    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner();
        int n = (int) fs.nextLong();
        int k = (int) fs.nextLong();

        long[] a = new long[n];
        long low = 0, high = 0;

        for (int i = 0; i < n; i++) {
            a[i] = fs.nextLong();
            low = Math.max(low, a[i]);
            high += a[i];
        }

        long ans = high;

        while (low <= high) {
            long mid = (low + high) / 2;

            if (canDivide(a, n, k, mid)) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        System.out.println(ans);
    }

    static boolean canDivide(long[] a, int n, int k, long maxSum) {
        int parts = 1;
        long curr = 0;

        for (int i = 0; i < n; i++) {
            if (curr + a[i] > maxSum) {
                parts++;
                curr = a[i];
                if (parts > k) return false;
            } else {
                curr += a[i];
            }
        }
        return true;
    }
}
