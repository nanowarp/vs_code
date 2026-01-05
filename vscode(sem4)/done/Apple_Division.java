import java.util.*;

public class Apple_Division {
    static long sum=0;
    static long res=Long.MAX_VALUE;

    static void subsets(int i,long cs,int[] arr){
        if(i==arr.length){
            res=Math.min(res,  Math.abs(sum-2*cs));
            return;
        }
        //Excluding element
        subsets(i+1,cs,arr);
        //inculde
        subsets(i+1,cs+arr[i],arr);
    }
    public static void main(String[] args) {
        Scanner in =new Scanner(System.in);
        int n=in.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=in.nextInt();
            sum+=arr[i];
        }
        
        subsets(0,0,arr);
        System.out.println(res); 
    }
}






    // public List<List<Integer>> subsets(int[] nums) {
    //     List<List<Integer>> result=new ArrayList<>();
    //     recc(0,nums,new ArrayList<>(),result);
    //     return result;
    // }
    // private void recc(int index,int[] nums,List<Integer> current,List<List<Integer>> result){
    //     result.add(new ArrayList<>(current));
    //     for(int i=index;i<nums.length;i++){
    //         current.add(nums[i]);
    //         recc(i++,nums,current,result);
    //         current.remove(current.size()-1);
    //     }
         
    // }
