import java.io.*;
import java.util.*;

public class IncreasingSubsequence {

    static class FastScanner {
        private final byte[] buffer = new byte[1 << 16];
        private int ptr = 0, len = 0;
        private final InputStream in = System.in;

        int read() throws IOException {
            if (ptr >= len) {
                len = in.read(buffer);
                ptr = 0;
                if (len <= 0) return -1;
            }
            return buffer[ptr++];
        }

        int nextInt() throws IOException {
            int c;
            do {
                c = read();
            } while (c <= ' ');
            int val = 0;
            while (c > ' ') {
                val = val * 10 + (c - '0');
                c = read();
            }
            return val;
        }
    }

    public static int lengthOfLIS(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n+1];
        
        // Arrays.fill(dp,1);
        // for(int i=0;i<n;i++){
        //     for(int j=0;j<i;j++){
        //         if(nums[i]>nums[j])
        //         dp[i]=Math.max(dp[i],dp[j]+1);
        //     }
        // }
        // int max=Integer.MIN_VALUE;
        // for(int i=0;i<n;i++) max=Math.max(max,dp[i]);
        // return max;
        


        int len = 0;

        for (int x : nums) {
            int idx = Arrays.binarySearch(dp, 0, len, x);
            if (idx < 0) idx = -(idx + 1);
            dp[idx] = x;
            if (idx == len) len++;
        }
        return len;
    }

    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner();
        int n = fs.nextInt();

        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = fs.nextInt();
        }

        System.out.println(lengthOfLIS(a));
    }
}









// int len = 0;

        // for (int x : nums) {
        //     int idx = Arrays.binarySearch(dp, 0, len, x);
        //     if (idx < 0) idx = -(idx + 1);
        //     dp[idx] = x;
        //     if (idx == len) len++;
        // }