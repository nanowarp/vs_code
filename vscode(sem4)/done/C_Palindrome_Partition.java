import java.io.*;
import java.util.*;

public class C_Palindrome_Partition {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        StringBuilder out = new StringBuilder();

        int t = fs.nextInt();
        while (t-- > 0) {
            int n = fs.nextInt();
            String s = fs.next();

            HashMap<Integer, Long> cnt = new HashMap<>();
            cnt.put(0, 1L);

            int mask = 0;
            long ans = 0;

            for (int i = 0; i < n; i++) {
                mask ^= 1 << (s.charAt(i) - 'a');

                ans += cnt.getOrDefault(mask, 0L);

                for (int b = 0; b < 26; b++) {
                    int m2 = mask ^ (1 << b);
                    ans += cnt.getOrDefault(m2, 0L);
                }

                cnt.put(mask, cnt.getOrDefault(mask, 0L) + 1);
            }

            out.append(ans).append('\n');
        }

        System.out.print(out);
    }

    static class FastScanner {
        byte[] buf = new byte[1 << 16];
        int ptr = 0, len = 0;
        InputStream in;

        FastScanner(InputStream in) {
            this.in = in;
        }

        int read() throws IOException {
            if (ptr >= len) {
                len = in.read(buf);
                ptr = 0;
                if (len <= 0) return -1;
            }
            return buf[ptr++];
        }

        int nextInt() throws IOException {
            int c, sign = 1, val = 0;
            do c = read(); while (c <= ' ');
            if (c == '-') {
                sign = -1;
                c = read();
            }
            while (c > ' ') {
                val = val * 10 + (c - '0');
                c = read();
            }
            return val * sign;
        }

        String next() throws IOException {
            int c;
            StringBuilder sb = new StringBuilder();
            do c = read(); while (c <= ' ');
            while (c > ' ') {
                sb.append((char) c);
                c = read();
            }
            return sb.toString();
        }
    }
}
