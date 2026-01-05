import java.io.*;
import java.util.*;

public class TrafficLights {

    
    static class FastScanner {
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
        FastScanner fs = new FastScanner();

        int x = fs.nextInt();
        int n = fs.nextInt();

        TreeSet<Integer> lights = new TreeSet<>();
        TreeMap<Integer, Integer> segments = new TreeMap<>();

        lights.add(0);
        lights.add(x);
        segments.put(x, 1);

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < n; i++) {
            int p = fs.nextInt();

            int left = lights.lower(p);
            int right = lights.higher(p);

            int oldLen = right - left;
            int cnt = segments.get(oldLen);
            if (cnt == 1) segments.remove(oldLen);
            else segments.put(oldLen, cnt - 1);

            segments.put(p - left, segments.getOrDefault(p - left, 0) + 1);
            segments.put(right - p, segments.getOrDefault(right - p, 0) + 1);

            lights.add(p);

            sb.append(segments.lastKey()).append(' ');
        }

        System.out.print(sb.toString());
    }
}
