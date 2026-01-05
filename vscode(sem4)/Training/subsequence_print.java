import java.util.*;

public class subsequence_print {
    // private int k=0,l;

    static void subsequence(String str,int k,int l){
        if(k>l) return;
        char c=str.charAt(k);
        
        System.out.println(subsequence(str, k++, l););
        System.out.println(str.charAt(k),subsequence(str, k++, l));
    }
    public static void main(String[] args) {
        Scanner in =new Scanner(System.in);
        String str=in.nextLine();
        int l=str.length();
        subsequence(str,0,l);
    }
}
