// import java.util.*;
// public class BookShop {
//     static int func1(int[] pages, int[] price, int i, int x) { 
//         if (i == pages.length || x == 0) {
//             return 0;
//         }
//         int exc = func1(pages, price, i + 1, x); 
//         int inc = 0;
//         if (price[i] <= x) {
//             inc = pages[i] + func1(pages, price, i + 1, x - price[i]);
//         }
//         return Math.max(inc, exc);
//     }
//     public static void main(String[] args) {
//         Scanner in =new Scanner(System.in);
//         int n=in.nextInt();
//         int x=in.nextInt();
//         int[] price=new int[n];
//         int[] pages=new int[n];
//         for(int i=0;i<n;i++){
//             price[i]=in.nextInt();
//         }
//         for(int i=0;i<n;i++){
//             pages[i]=in.nextInt();
//         }
//         int res=func1(pages, price, 0,x);
//         System.out.println(res);

//     }
// }


import java.util.*;

public class BookShop {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();
        int x = in.nextInt();

        int[] price = new int[n];
        int[] pages = new int[n];

        for (int i = 0; i < n; i++) price[i] = in.nextInt();
        for (int i = 0; i < n; i++) pages[i] = in.nextInt();

        int[] dp = new int[x + 1];

        for (int i = 0; i < n; i++) {
            for (int money = x; money >= price[i]; money--) {
                
                dp[money] = Math.max(dp[money], pages[i] + dp[money - price[i]]);
            }
        }

        System.out.println(dp[x]);
    }
}

