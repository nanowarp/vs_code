import java.io.*;
import java.util.*;

public class Apartments {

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

        long nextLong() throws IOException {
            int c;
            while ((c = readByte()) <= ' ') ;
            boolean neg = false;
            if (c == '-') {
                neg = true;
                c = readByte();
            }
            long val = 0;
            while (c > ' ') {
                val = val * 10 + (c - '0');
                c = readByte();
            }
            return neg ? -val : val;
        }
    }

    public static void main(String[] args) throws Exception {
        FastReader fr = new FastReader();

        int n = (int) fr.nextLong();
        int m = (int) fr.nextLong();
        long k = fr.nextLong();

        long[] a = new long[n];
        long[] b = new long[m];

        for (int i = 0; i < n; i++) a[i] = fr.nextLong();
        for (int i = 0; i < m; i++) b[i] = fr.nextLong();

        Arrays.sort(a);
        Arrays.sort(b);

        int i = 0, j = 0, ans = 0;

        while (i < n && j < m) {
            if (b[j] < a[i] - k) {
                j++;
            } else if (b[j] > a[i] + k) {
                i++;
            } else {
                ans++;
                i++;
                j++;
            }
        }

        System.out.println(ans);
    }
}
