import java.io.*;
import java.util.*;

public class FerrisWheel {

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

        int[] p = new int[n];
        for (int i = 0; i < n; i++) p[i] = fr.nextInt();

        Arrays.sort(p);

        int i = 0, j = n - 1;
        int gondolas = 0;

        while (i <= j) {
            if (p[i] + p[j] <= x) {
                i++;
            }
            j--;
            gondolas++;
        }

        System.out.println(gondolas);
    }
}
