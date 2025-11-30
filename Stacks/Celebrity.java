import java.util.*;
public class Celebrity {
    static int isCelebrity(int[][] mat, int n){
        Stack<Integer> s = new Stack<>();
        for (int i = 0; i < n; i++) {
            s.push(i);
        }
        while(s.size()>1){
            int v1 = s.pop();
            int v2 = s.pop();
            if(mat[v1][v2]==0) s.push(v1); // v1 can be celebrity, v2 cannot be celebrity;
            else if(mat[v2][v1]==0) s.push(v2); //v2 can be celebrity, v1 cannot be celebrity;
        }
        if (s.isEmpty()) return -1;
        int potential = s.pop();

        for (int j = 0; j < n; j++) {
            if(mat[potential][j]==1) return -1;
        }

        for (int i = 0; i < n; i++) {
            if (potential==i) continue;
            if (mat[i][potential]==0) return -1;
        }

        return potential;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n: ");
        int n = sc.nextInt();
        int[][] mat = new int[n][n];
        System.out.println("Enter Matrix Element");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                mat[i][j] = sc.nextInt();
            }
        }
        System.out.println("Matrix: ");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(mat[i][j] + " ");
            }
            System.out.println();
        }
        int ans = isCelebrity(mat, n);
        if (ans==-1){
            System.out.println("there is no celebrity");
        }else{
            System.out.println(ans + " is celebrity.");
        }

    }
}
