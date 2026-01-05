import java.util.*;

public class Subarray_Sums_II {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        long k = sc.nextLong();
        long[] arr = new long[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextLong();
        }
        int l = 0 ;
        long sum = 0;
        long count = 0;
        for (int j = 0; j < n; j++) {
            for (int i = j; i < n; i++) {
                sum += arr[i];
                while (sum > k && l <= i) {
                    sum -= arr[l];
                    l++;

                }
                if (sum == k) {
                     
                    count++;
                }
            }
        }
        System.out.println(count);

    }
}
