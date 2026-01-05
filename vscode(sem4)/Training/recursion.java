package Training;
class recursion{
    void function1(int n){// 1-->n (non tail)
        if(n==0) return;
        function1(n-1);
        System.out.println(n);
    }
    // have to do tail recursion using 1-->n
    void function2(int n,int l){
        int l=1;
        if(n==0) return;
        System.out.println(l);
        function2(n-1,l++);
    }

    void function(int n){// n-->1
        if(n==0) return;
        System.out.println(n);
        function(n-1);
    }
    static void function3(int n){//done
        
        // *
        // ** 
        // ***
        
        if(n==0) return;
        function3(n-1);
        for(int i=0;i<n;i++){
            System.out.print("*");
        }
        System.out.println();
        
    }

    static void function4(int n){
        /* 
         * ***
         * **
         * *
         * **
         * ***
         */
        int k=n;
        if(k==0){
            if(k>n) return;
            for(int i=0;i<=k;i++){
                System.out.print("*");
            }
            System.out.println();
            function4(n);
        }
        for(int i=0;i<k;i++){
            System.out.print("*");
        }
        System.out.println();
        function4( k-1);
        
    }
    public static void main(String args[]){
        int k=1;
        int n=3;
        function4(n);
    }
}