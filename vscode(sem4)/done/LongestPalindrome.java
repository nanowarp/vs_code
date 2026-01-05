import java.io.*;

public class LongestPalindrome {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();

        if (s == null || s.length() == 0) {
            System.out.println("");
            return;
        }
 
        StringBuilder t = new StringBuilder();
        t.append('^');
        for (int i = 0; i < s.length(); i++) {
            t.append('#').append(s.charAt(i));
        }
        t.append("#$");

        char[] arr = t.toString().toCharArray();
        int[] p = new int[arr.length];

        int center = 0, right = 0;
        int maxLen = 0, centerIndex = 0;

        for (int i = 1; i < arr.length - 1; i++) {
            int mirror = 2 * center - i;

            if (i < right) {
                p[i] = Math.min(right - i, p[mirror]);
            }

            while (arr[i + 1 + p[i]] == arr[i - 1 - p[i]]) {
                p[i]++;
            }

            if (i + p[i] > right) {
                center = i;
                right = i + p[i];
            }

            if (p[i] > maxLen) {
                maxLen = p[i];
                centerIndex = i;
            }
        }

        int start = (centerIndex - maxLen) / 2;
        System.out.println(s.substring(start, start + maxLen));
    }
}
