import java.util.Scanner;

public class Maze {
     static int countPaths(int i, int j, int n, int m){
         if (i==n-1 || j==m-1){
             return 1;
         }

         int downSteps = countPaths(i, j+1, n, m);

         int rightsteps = countPaths(i+1, j, n, m);

         return downSteps + rightsteps;
     }

        public static void main(String[] args){

             Scanner sc = new Scanner(System.in);

             System.out.println("Enter n: ");
             int n = sc.nextInt();

             System.out.println("Enter m: ");
             int m = sc.nextInt();

             int ans = countPaths(0, 0, n, m);
             System.out.println(("Total paths are: " + ans));

        }
}
