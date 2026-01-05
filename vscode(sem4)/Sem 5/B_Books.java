import java.util.*;

public class B_Books {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int count = 0, max = 0;
        int n = sc.nextInt();
        int k = sc.nextInt();
        int[] arr = new int[n];
        
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int m = k;
        for (int j = 0; j < n; j++) {
            k = m;
            for (int i = j; i < n; i++) {
                if (arr[i] <= k) {
                    count++;
                    k = k - arr[i];
                }else break;

            }
            max = Math.max(max, count);
            count = 0;
        }
        System.out.println(max);
    }
}
