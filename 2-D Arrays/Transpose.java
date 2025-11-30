import java.util.*;
public class Transpose {

//    Print Matrix;
    static void printMat(int[][] mat, int n, int m) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print(mat[i][j] + " ");
            }
            System.out.println();
        }
    }

//    Transpose Matrix;
    static void transposeMat(int[][] mat, int n, int m){
        for(int i=0; i<n; i++){
            for(int j=i; j<m; j++){
                int temp = mat[i][j];
                mat[i][j] = mat[j][i];
                mat[j][i] = temp;
            }
        }
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter row of matrix: ");
        int n = sc.nextInt();
        System.out.println("Enter column of matrix: ");
        int m = sc.nextInt();

        int[][] mat = new int[n][m];

        System.out.println("Enter elements of Matrix: ");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                mat[i][j] = sc.nextInt();
            }
        }
        System.out.println(" Original Matrix: ");
        printMat(mat, n, m);

        System.out.println(" Transposed Matrix: ");
        transposeMat(mat, n, m);
        printMat(mat, n, m);

    }
}
