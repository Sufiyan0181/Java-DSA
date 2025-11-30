import java.util.*;

public class MatrixMultiplication {
    // Print matrix;
    static void printMat(int[][] mat, int n, int m) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print(mat[i][j] + " ");
            }
            System.out.println();
        }
    }

    // Multiplication;
    static int[][] matMul(int[][] mat1, int[][] mat2, int n1, int m1, int n2, int m2) {
        int[][] mat3 = new int[n1][m2];
        for (int i = 0; i < n1; i++) {
            for (int j = 0; j < m2; j++) {
                for (int k = 0; k < m1; k++) {
                    mat3[i][j] += mat1[i][k] * mat2[k][j];
                }
            }
        }
        return mat3;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter row of matrix 1: ");
        int n1 = sc.nextInt();
        System.out.println("Enter column of matrix 1: ");
        int m1 = sc.nextInt();
        System.out.println("Enter row of matrix 2: ");
        int n2 = sc.nextInt();
        System.out.println("Enter column of matrix 2: ");
        int m2 = sc.nextInt();

        // Check if matrix multiplication is possible
        if (m1 != n2) {
            System.out.println("Matrix multiplication is not possible with these dimensions.");
            return;
        }

        int[][] mat1 = new int[n1][m1];
        int[][] mat2 = new int[n2][m2];

        System.out.println("Enter elements of Matrix 1: ");
        for (int i = 0; i < n1; i++) {
            for (int j = 0; j < m1; j++) {
                mat1[i][j] = sc.nextInt();
            }
        }
        System.out.println("Matrix 1:");
        printMat(mat1, n1, m1);

        System.out.println("Enter elements of Matrix 2: ");
        for (int i = 0; i < n2; i++) {
            for (int j = 0; j < m2; j++) {
                mat2[i][j] = sc.nextInt();
            }
        }
        System.out.println("Matrix 2:");
        printMat(mat2, n2, m2);

        int[][] productMatrix = matMul(mat1, mat2, n1, m1, n2, m2);
        System.out.println("Product matrix is: ");
        printMat(productMatrix, n1, m2);
    }
}
