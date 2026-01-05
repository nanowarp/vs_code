import java.io.*;
import java.util.*;

public class A_String_Game {

    static String t, p;
    static int[] order;
    static int n;

    static boolean can(int k) {
        boolean[] removed = new boolean[n];

        // mark first k removed positions
        for (int i = 0; i < k; i++) {
            removed[order[i]] = true;
        }

        int j = 0; // pointer for p
        for (int i = 0; i < n && j < p.length(); i++) {
            if (!removed[i] && t.charAt(i) == p.charAt(j)) {
                j++;
            }
        }
        return j == p.length();
    }

    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);

        t = fs.next();
        p = fs.next();
        n = t.length();

        order = new int[n];
        for (int i = 0; i < n; i++) {
            order[i] = fs.nextInt() - 1; // convert to 0-based
        }

        int left = 0, right = n, ans = 0;

        while (left <= right) {
            int mid = (left + right) / 2;
            if (can(mid)) {
                ans = mid;
                left = mid + 1; // try removing more
            } else {
                right = mid - 1;
            }
        }

        System.out.println(ans);
    }

    // Fast input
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

        String next() throws IOException {
            StringBuilder sb = new StringBuilder();
            int c;
            do c = read(); while (c <= ' ');
            while (c > ' ') {
                sb.append((char) c);
                c = read();
            }
            return sb.toString();
        }

        int nextInt() throws IOException {
            int c, sign = 1, res = 0;
            do c = read(); while (c <= ' ');
            if (c == '-') { sign = -1; c = read(); }
            while (c > ' ') {
                res = res * 10 + (c - '0');
                c = read();
            }
            return res * sign;
        }
    }
}
