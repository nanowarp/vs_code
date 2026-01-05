import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Tower_of_Hanoi {

    static void func1(int n, char s, char h, char d) {
        if (n == 0) return;
        func1(n - 1, s, d, h);
        System.out.println(s + " " + d);
        func1(n - 1, h, s, d);
    }

    public static void main(String[] args) throws NumberFormatException, IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
 
        int steps = (int) (Math.pow(2, n) - 1);
        System.out.println(steps);
 
        func1(n, '1', '2', '3');
    }
}
