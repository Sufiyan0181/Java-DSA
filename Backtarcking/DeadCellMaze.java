import java.util.Scanner;

public class DeadCellMaze {
    static void countPaths(int[][] maze,int sr, int sc, int er, int ec, String str){
        if(sr<0 || sc<0) return;
        if(sr> er || sc>ec) return;
        if(maze[sr][sc]==-1) return;
        if(sr==maze.length-1 && sc==maze.length-1){
            System.out.println(str);
            return;
        }
        if(maze[sr][sc]==0){
            return;
        }
        maze[sr][sc] = -1;

        //down
        countPaths(maze, sr+1, sc, er, ec, str+"D");

        //right
        countPaths(maze, sr, sc+1, er, ec,str+"R");

        //up
        countPaths(maze, sr-1, sc, er, ec, str+"U");

        countPaths(maze, sr, sc-1, er, ec, str+"L");

        maze[sr][sc] = 1;



    }

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter n: ");
        int n = sc.nextInt();

        System.out.println("Enter maze element: ");
        int[][] maze = { { 1, 1, 1 },
                         { 1, 0, 1},
                         { 1, 1, 1} };

        countPaths(maze, 0, 0, n-1, n-1,  "");
    }
}
