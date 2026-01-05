import java.io.*;
import java.util.*;

public class RoomAllocation {

    // Fast Input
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
            boolean neg = false;
            if (c == '-') {
                neg = true;
                c = read();
            }
            long val = 0;
            while (c > ' ') {
                val = val * 10 + (c - '0');
                c = read();
            }
            return neg ? -val : val;
        }
    }

    static class Customer {
        long start, end;
        int idx;
        Customer(long s, long e, int i) {
            start = s;
            end = e;
            idx = i;
        }
    }

    static class Room {
        long end;
        int id;
        Room(long e, int i) {
            end = e;
            id = i;
        }
    }

    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner();
        int n = (int) fs.nextLong();

        Customer[] arr = new Customer[n];
        for (int i = 0; i < n; i++) {
            long a = fs.nextLong();
            long b = fs.nextLong();
            arr[i] = new Customer(a, b, i);
        }

        Arrays.sort(arr, (x, y) -> Long.compare(x.start, y.start));

        PriorityQueue<Room> pq = new PriorityQueue<>(
            (x, y) -> Long.compare(x.end, y.end)
        );

        int rooms = 0;
        int[] ans = new int[n];

        for (Customer c : arr) {
            if (!pq.isEmpty() && pq.peek().end < c.start) {
                Room r = pq.poll();
                ans[c.idx] = r.id;
                r.end = c.end;
                pq.add(r);
            } else {
                rooms++;
                ans[c.idx] = rooms;
                pq.add(new Room(c.end, rooms));
            }
        }

        StringBuilder sb = new StringBuilder();
        sb.append(rooms).append('\n');
        for (int i = 0; i < n; i++) {
            sb.append(ans[i]).append(' ');
        }
        System.out.print(sb);
    }
}
