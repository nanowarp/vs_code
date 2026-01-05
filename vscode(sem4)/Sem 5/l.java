import java.util.*;
class Solution {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        int sumEven=0,sumOdd=0,max=0;
        for(int i=1;i<=n*2;i++){
            if(n%2==0){
                sumEven=sumEven+n;
            }else sumOdd=sumOdd+n;
        }
        int min=Math.min(sumEven,sumOdd);
        for(int j=min;j>0;j--){
            if(sumEven%j==0 && sumOdd%j==0) {
                max=Math.max(max,j);
                }
        }
        System.out.println(max);
    }
}