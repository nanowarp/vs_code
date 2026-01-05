import java.io.*;
import java.util.*;

public class D_Make_a_Palindrome {

    static boolean isPalindrome(List<Integer> arr) {
        int l = 0, r = arr.size() - 1;
        while (l < r) {
            if (!arr.get(l).equals(arr.get(r))) return false;
            l++;
            r--;
        }
        return true;
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder out = new StringBuilder();
        int t = Integer.parseInt(br.readLine());

        while (t-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int k = Integer.parseInt(st.nextToken());

            int[] a = new int[n];
            st = new StringTokenizer(br.readLine());
            for (int i = 0; i < n; i++) a[i] = Integer.parseInt(st.nextToken());

            if (k == 1) {
                out.append("YES\n");
                continue;
            }

            int[] freq = new int[n + 1];
            for (int x : a) freq[x]++;

            int[] pref = new int[n + 1];
            for (int i = 1; i <= n; i++) {
                pref[i] = pref[i - 1] + freq[i];
            }

            List<Integer> forced = new ArrayList<>();
            for (int x : a) {
                if (pref[x] < k) {
                    forced.add(x);
                }
            }

            out.append(isPalindrome(forced) ? "YES\n" : "NO\n");
        }

        System.out.print(out);
    }
}
