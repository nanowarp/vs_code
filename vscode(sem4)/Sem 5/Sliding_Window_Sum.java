 import java.util.*;

public class Sliding_Window_Sum {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int k = in.nextInt();

        long[] make = new long[4];
        for (int i = 0; i < 4; i++) {
            make[i] = in.nextLong();
        }

        long[] arr = new long[n];
        arr[0] = make[0];
        for (int i = 1; i < n; i++) {
            arr[i] = ((make[1] * arr[i - 1]) + make[2]) % make[3];
        }

        long[] su = new long[n - k + 1];
        long sum = 0;

         
        for (int i = 0; i < k; i++) {
            sum += arr[i];
        }
        su[0] = sum;

        
        for (int i = k; i < n; i++) {
            sum += arr[i] - arr[i - k];
            su[i - k + 1] = sum;
        }

        long m = 0;
        for (long val : su) {
            m ^= val;
        }
        System.out.println(m);
    }
}
