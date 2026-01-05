import java.util.*;

public class A_Boredom {
    static void func1(int n){

    }
    public static void main(String[] args) {
        Scanner in =new Scanner(System.in);
        int n=in.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=in.nextInt();
        }
        int[] freq=new int[n+1];
        for(int i=0;i<n;i++){
            freq[arr[i]]++;
        }
        
        
        func1(n);
    }
}
