import java.io.*;
import java.util.*;

public class JosephusProblemI {

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        ArrayDeque<Integer> q = new ArrayDeque<>();
        for (int i = 1; i <= n; i++) {
            q.add(i);
        }

        StringBuilder sb = new StringBuilder();
        boolean skip = false;

        while (!q.isEmpty()) {
            int curr = q.poll();

            if (skip) {
                sb.append(curr).append(" ");
            } else {
                q.add(curr);
            }

            skip = !skip;
        }

        System.out.println(sb.toString().trim());
    }
}
