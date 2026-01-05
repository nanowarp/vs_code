import java.io.*;
import java.util.*;

public class FactoryMachines {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        long t = Long.parseLong(st.nextToken());

        long[] k = new long[n];
        st = new StringTokenizer(br.readLine());
        long minTime = Long.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            k[i] = Long.parseLong(st.nextToken());
            minTime = Math.min(minTime, k[i]);
        }

        long left = 0;
        long right = minTime * t;
        long ans = right;

        while (left <= right) {
            long mid = (left + right) / 2;
            long products = 0;

            for (long time : k) {
                products += mid / time;
                if (products >= t) break;
            }

            if (products >= t) {
                ans = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        System.out.println(ans);
    }
}
