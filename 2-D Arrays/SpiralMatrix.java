import java.util.Scanner;

public class SpiralMatrix {

//    Print matrix
    static void printMat(int[][] mat) {
        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++) {
                System.out.print(mat[i][j] + " ");
            }
            System.out.println();
        }
    }

    static void spiralMat(int[][] mat, int r, int c){
        int lc =0, rc= c-1;
        int tr =0, br= r-1;
        int count = 0;
        while(count < r*c){
            //top row;
            for(int i=lc; i<=rc && count < r*c; i++){
                System.out.print(mat[tr][i] + " ");
                count++;
            }
            tr++;
            //right column
            for(int i=tr; i<=br && count < r*c; i++){
                System.out.print(mat[i][rc] + " ");
                count++;
            }
            rc--;
            //bottom row;
            for(int i=rc; i>=lc && count < r*c; i--){
                System.out.print(mat[br][i] + " ");
                count++;
            }
            br--;
            //left row
            for(int i=br; i>=tr && count < r*c; i--){
                System.out.print(mat[i][lc] + " ");
                count++;
            }
            lc++;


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
        printMat(mat);

        System.out.println("Spiral order of matrix: ");
        spiralMat(mat, n, m);





    }

}
