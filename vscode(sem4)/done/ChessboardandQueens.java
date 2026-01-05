import java.util.*;

public class ChessboardandQueens {
    static int count=0;
    static void check(int n){

    }
    static void backtrack(int c,char[][] grid){
        if(c==8){
            count++;
            return;
        }
        for(int r=0;r<8;r++){
            if(isSafe(r,c,grid)){
                grid[r][c]='Q';
                backtrack(c+1, grid);
                grid[r][c]='.';
            }
        }
    }
    public static void main(String[] args) {
        Scanner in =new Scanner(System.in);
        int n=8;
        char[][] grid=new char[n][n];

        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                grid[i][j]=in.next().charAt(0);
            }
        }
        backtrack(0, grid);

        
        in.close();
    }
}
