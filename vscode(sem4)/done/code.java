import java.util.*;

public class code {
    static int steps=0;
    static void func1(int n,char s,char d,char h){
        if(n==1){
            steps++;
            return;
        }
        func1(n, s, d, h);
        steps++;
        func1(n, h, s, d);
        
    }
    public static void main(String[] args) {
        Scanner in =new Scanner(System.in);
        int n=in.nextInt();
        func1(n,'a','b','c');
        System.out.println(steps);
    }
}