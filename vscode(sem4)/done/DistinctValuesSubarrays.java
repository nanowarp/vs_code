import java.io.*;
import java.util.*;

public class DistinctValuesSubarrays {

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

        int nextInt() throws IOException {
            int c;
            do {
                c = read();
            } while (c <= ' ');
            int val = 0;
            while (c > ' ') {
                val = val * 10 + (c - '0');
                c = read();
            }
            return val;
        }
    }

    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner();
        int n = fs.nextInt();

        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = fs.nextInt();
        }

        HashSet<Integer> set = new HashSet<>();
        long ans = 0;
        int left = 0;

        for (int right = 0; right < n; right++) {
            while (set.contains(a[right])) {
                set.remove(a[left]);
                left++;
            }
            set.add(a[right]);
            ans += (right - left + 1);
        }

        System.out.println(ans);
    }
}
