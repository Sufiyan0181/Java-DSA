import java.util.Scanner;

public class SpiralMatrix2 {

    static  Scanner sc = new Scanner(System.in);

    //    Print matrix
    static void printMat(int[][] mat) {
        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++) {
                System.out.print(mat[i][j] + " ");
            }
            System.out.println();
        }
    }
    //spiral matrix
    static void fillSpiralMat(int[][] mat, int r, int c){
        int lc =0, rc= c-1;
        int tr =0, br= r-1;
        int count = 0;
        while(count < r*c){
            //top row;
            for(int i=lc; i<=rc && count < r*c; i++){
                mat[tr][i] =  sc.nextInt();
                count++;
            }
            tr++;
            //right column
            for(int i=tr; i<=br && count < r*c; i++){
                mat[i][rc] = sc.nextInt();
                count++;
            }
            rc--;
            //bottom row;
            for(int i=rc; i>=lc && count < r*c; i--){
                mat[br][i] = sc.nextInt();
                count++;
            }
            br--;
            //left row
            for(int i=br; i>=tr && count < r*c; i--){
                mat[i][lc] = sc.nextInt();
                count++;
            }
            lc++;

        }
    }
    public static void main(String[] args){

        System.out.println("Enter row of matrix: ");
        int n = sc.nextInt();
        System.out.println("Enter column of matrix: ");
        int m = sc.nextInt();

        int[][] mat = new int[n][m];

        System.out.println("Enter matrix element in spiral order;");
        fillSpiralMat(mat,n,m);

        System.out.println("Spiral matrix ");
        printMat(mat);






    }

}
