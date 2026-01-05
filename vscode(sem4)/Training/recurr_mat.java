package Training;

import java.util.Scanner;

public class recurr_mat {
    static void func1(int n,int m){
        if(n==1 && m==1){
            return 1;
        }
        int D=func1(n--, m);
        int R=func1(n, m--);
        System.out.println( D+R);
    }
    public static void main(String[] args) {
        Scanner in =new Scanner(System.in);
        int n=3;
        int m=2;
        func1(n,m);
    }
}
