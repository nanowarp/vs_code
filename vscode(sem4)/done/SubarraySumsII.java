import java.io.*;
import java.util.*;

public class SubarraySumsII {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        long x = Long.parseLong(st.nextToken());

        long[] a = new long[n];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            a[i] = Long.parseLong(st.nextToken());
        }

        Map<Long, Long> freq = new HashMap<>();
        freq.put(0L, 1L);

        long sum = 0;
        long answer = 0;

        for (int i = 0; i < n; i++) {
            sum += a[i];
            answer += freq.getOrDefault(sum - x, 0L);
            freq.put(sum, freq.getOrDefault(sum, 0L) + 1);
        }

        System.out.println(answer);
    }
}
