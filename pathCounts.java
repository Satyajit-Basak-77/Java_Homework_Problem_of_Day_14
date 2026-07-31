package Java_Homework_Problem_of_Day_14;

public class pathCounts {
    public static int paths(int i, int j, int n, int m){
        if(i==n || j==m){
            return 0;
        }
        if(i == n-1 && j == m-1){
            return 1;
        }

        // move down
        int down = paths(i+1, j, n, m);
        // move right
        int right = paths(i, j+1, n, m);
        // move in diagonal
        int diag = paths(i+1, j+1, n, m);

        return down + right + diag;
    }
    public static void main(String[] args){
        int n = 3, m = 3;
        int totalPaths = paths(0, 0, n, m);
        System.out.println(totalPaths);
    }
}