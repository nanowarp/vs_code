import java.io.*;
import java.util.*;

public class FindingBorders {

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();
        int n = s.length();

        int[] lps = new int[n];
        for (int i = 1, len = 0; i < n; ) {
            if (s.charAt(i) == s.charAt(len)) {
                lps[i++] = ++len;
            } else if (len > 0) {
                len = lps[len - 1];
            } else {
                lps[i++] = 0;
            }
        }

        ArrayList<Integer> borders = new ArrayList<>();
        int len = lps[n - 1];
        while (len > 0) {
            borders.add(len);
            len = lps[len - 1];
        }

        Collections.sort(borders);

        StringBuilder sb = new StringBuilder();
        for (int x : borders) sb.append(x).append(' ');
        System.out.println(sb.toString().trim());
    }
}
