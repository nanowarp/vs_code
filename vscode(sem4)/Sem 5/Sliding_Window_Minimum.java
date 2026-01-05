 import java.util.*;

public class Sliding_Window_Minimum {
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
        long min = 0;
         
        int l=1; //

        // //brute force 
        // for(int j=0;j<n-k+1;j++){
        //     min=arr[j];
        //     for (int i = j; i <j+k; i++) {
        //         min=Math.min(min,arr[i]);
        //     }
        //     m^= min;
        //     // min=0;
        // }
        min=arr[0];
        int a=0;
        for(int j=0;j<k;j++){
             
            min=Math.min(min,arr[j]);
            a=j;
             
        }
        su[0]=min;
 
        //efficient 
        // min=arr[a-k+2];
        while(k<n){
            for(int j=1;j<k+1;j++){
                min=arr[j];
                min=Math.min(min,arr[j]);
                su[l++]=min;
            }
        k++; 
        } 
        // for (int i = k; i < n; i++) {
        //     sum += arr[i] - arr[i - k];
        //     su[i - k + 1] = min;
        // }

        long m = 0;
        for (long val : su) {
            m ^= val;
        }
        System.out.println(m);
    }
}
