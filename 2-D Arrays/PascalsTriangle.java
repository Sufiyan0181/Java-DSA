import java.util.*;
public class PascalsTriangle {

    //    Print Matrix;
    static void printMat(int[][] mat) {
        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++) {
                System.out.print(mat[i][j] + " ");
            }
            System.out.println();
        }
    }
//    print Pascal's triangle;
    static int[][] pascalTriangle(int n){
        int[][] pasMat = new int[n][];
        for(int i=0; i<n; i++){
//            column;
            pasMat[i] = new int[i+1];
//            first and last element is 1
            pasMat[i][0] = pasMat[i][i] =1;
//            pasMat;
            for(int j=1; j<i; j++){
                pasMat[i][j] = pasMat[i-1][j] + pasMat[i-1][j-1];
            }
        }
        return pasMat;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter row of matrix: ");
        int n = sc.nextInt();

        int[][] pasMat = pascalTriangle(n);
        printMat(pasMat);
        

    }
}
