// import java.io.BufferedReader;
// import java.io.IOException;
// import java.io.InputStreamReader;
// import java.util.StringTokenizer; 

// public class Exponentiation {
//     static final long MOD=1000000007;
//     // static long func1(long a,long b ) {
//     //     if(b==0) return 1;
//     //     long half=func1(a,b/2) ;
//     //     if(b%2==0){
//     //         return ((half*half)%MOD);
//     //     }else{
//     //         return(((half*half)%MOD*(a))%MOD);
//     //     } 
//     // }

// //     static long func1(long a, long b ) {
// //     if (b == 0) return 1;

// //     long half = func1(a, b / 2) % MOD;

// //     long res = (half * half) % MOD;

// //     if (b % 2 == 1) {
// //         res = (res * (a % MOD)) % MOD;
// //     }

// //     return res;
// // }

//     static long power(long a, long b) {
//         long result = 1;
//         a %= MOD;

//         while (b > 0) {
//             if ((b & 1) == 1)
//                 result = (result * a) % MOD;

//             a = (a * a) % MOD;
//             b >>= 1;
//         }
//         return result;
//     }
//     public static void main(String[] args) throws NumberFormatException, IOException {
//         BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

//         int n = Integer.parseInt(br.readLine());
//         for(int i=0;i<n;i++){
//             StringTokenizer st = new StringTokenizer(br.readLine());
//             long a=Long.parseLong(st.nextToken());
//             long b=Long.parseLong(st.nextToken());
//             System.out.println(power(a,b));
//         }
         
//     }
// }


import java.io.*;
import java.util.*;

public class Exponentiation {
    static final long MOD = 1000000007;

    static long power(long a, long b) {
        long result = 1;
        a %= MOD;

        while (b > 0) {
            if ((b & 1) == 1)
                result = (result * a) % MOD;

            a = (a * a) % MOD;
            b >>= 1;
        }
        return result;
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int n = Integer.parseInt(br.readLine());

        while (n-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            long a = Long.parseLong(st.nextToken());
            long b = Long.parseLong(st.nextToken());

            sb.append(power(a, b)).append('\n');
        }

        System.out.print(sb.toString());
    }
}
