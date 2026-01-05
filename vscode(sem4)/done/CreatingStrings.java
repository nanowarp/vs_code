import java.util.*;

public class CreatingStrings {
    static void subsets(int i,long cs,String n){
        if(i==n.length()){
            res=Math.min(res,  Math.abs(sum-2*cs));
            return;
        }
        //Excluding element
        subsets(i+1,cs,n);
        //inculde
        subsets(i+1,cs+arr[i],n);
    }
    public static void main(String[] args) {
        Scanner in =new Scanner(System.in);
        String n=in.nextLine();
        int l=n.length();
        System.out.println(Math.pow(2,l));
        subsets(n);
    }
}










// import java.util.*;

// public class CreatingStrings {

//     static List<String> result = new ArrayList<>();
//     static boolean[] used;

//     static void generate(String s, String current) {
//         if (current.length() == s.length()) {
//             result.add(current);
//             return;
//         }

//         for (int i = 0; i < s.length(); i++) {
//             if (used[i]) continue;
//             if (i > 0 && s.charAt(i) == s.charAt(i - 1) && !used[i - 1]) continue;

//             used[i] = true;
//             generate(s, current + s.charAt(i));
//             used[i] = false;
//         }
//     }

//     public static void main(String[] args) {
//         Scanner in = new Scanner(System.in);

//         String s = in.nextLine();
//         char[] arr = s.toCharArray();
//         Arrays.sort(arr);
//         s = new String(arr);

//         used = new boolean[s.length()];

//         generate(s, "");

//         System.out.println(result.size());
//         for (String str : result) System.out.println(str);
//     }
// }

