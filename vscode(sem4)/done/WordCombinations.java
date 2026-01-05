import java.io.*;
import java.util.*;

public class WordCombinations {

    static final int MOD = 1_000_000_007;
 
    static class TrieNode {
        TrieNode[] next = new TrieNode[26];
        boolean isEnd;
    }

    static TrieNode root = new TrieNode();

    static void insert(String word) {
        TrieNode cur = root;
        for (char c : word.toCharArray()) {
            int idx = c - 'a';
            if (cur.next[idx] == null)
                cur.next[idx] = new TrieNode();
            cur = cur.next[idx];
        }
        cur.isEnd = true;
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String s = br.readLine();
        int n = s.length();

        int k = Integer.parseInt(br.readLine());

        for (int i = 0; i < k; i++) {
            insert(br.readLine());
        }

        int[] dp = new int[n + 1];
        dp[n] = 1;  

        for (int i = n - 1; i >= 0; i--) {
            TrieNode cur = root;
            for (int j = i; j < n; j++) {
                int idx = s.charAt(j) - 'a';
                if (cur.next[idx] == null) break;

                cur = cur.next[idx];
                if (cur.isEnd) {
                    dp[i] = (dp[i] + dp[j + 1]) % MOD;
                }
            }
        }

        System.out.println(dp[0]);
    }
}
