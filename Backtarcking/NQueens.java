import java.util.*;
public class NQueens {

    static boolean isSafe(char[][] board, int row, int column){
        for (int i = row-1; i >= 0 ; i--) {
            if(board[i][column]=='Q'){
                return false;
            }
        }
        for (int i= row-1, j=column-1; i >= 0 && j>=0 ; i--, j--) {
            if(board[i][j]=='Q'){
                return false;
            }
        }
        for (int i= row-1, j=column+1; i >= 0 && j< board.length ; i--, j++) {
            if(board[i][j]=='Q'){
                return false;
            }
        }
        return true;
    }
    static void print(char [][] mat){
        System.out.println("________CHESS BOARD_______");
        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat.length; j++) {
                System.out.print(mat[i][j]+ " ");
            }
            System.out.println();
        }
    }
    static void nQueens(char[][] board, int row){
        if (row==board.length){
            print(board);
            return;
        }
        for(int col=0; col<board.length; col++){
            if(isSafe(board, row, col)){
                board[row][col] = 'Q';
                nQueens(board, row +1);
                board[row][col] = 'x';
            }
        }

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter no. of Rows & Columns: ");
        int n= sc.nextInt();

        char[][] board = new char[n][n];

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                board[i][j] = 'x';
            }
        }
        nQueens(board, 0);
    }
}
