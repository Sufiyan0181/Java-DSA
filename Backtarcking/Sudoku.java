import java.util.Scanner;

public class Sudoku {
    //print matrix function;
    static void print(int[][] mat){
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                System.out.print(mat[i][j] + " ");
            }
            System.out.println();
        }
    }
    // isSafe function;
    static boolean isSafe(int[][] grid, int row, int col, int digit){
        //row
        for (int i = 0; i < 9; i++) {
            if(grid[row][i] == digit){
                return false;
            }
        }
        //col
        for (int i = 0; i < 9; i++) {
            if(grid[i][col]==digit){
                return false;
            }
        }

        int sc = (col/3)*3;
        int sr = (row/3)*3;
        for (int i = sr; i < sr+3; i++) {
            for (int j = sc; j < sc+3; j++) {
                if(grid[i][j]== digit){
                    return false;
                }
            }
        }

        return true;
    }

    //sudoku Solver function;
    static boolean sudokuSolver(int[][] grid, int row, int col){
        //base case
        if(row==9){
            return true;
        }
        int newCol = col+1, newRow = row;
        if(col+1==9){
            newRow = row+1;
            newCol=0;
        }
        if(grid[row][col]!=0){
            return (sudokuSolver(grid, newRow, newCol));
        }
        //recursion
        for (int i = 1; i <=9; i++) {
            if(isSafe(grid, row, col, i)){
                grid[row][col] = i;
                if(sudokuSolver(grid, newRow, newCol)){
                    return true;
                }
                grid[row][col] = 0;
            }
        }
        //return statement
        return false;
    }

    //main function;
    public static void main(String[] args) {

        int[][] grid = {
                {5, 3, 0, 0, 7, 0, 0, 0, 0},
                {6, 0, 0, 1, 9, 5, 0, 0, 0},
                {0, 9, 8, 0, 0, 0, 0, 6, 0},
                {8, 0, 0, 0, 6, 0, 0, 0, 3},
                {4, 0, 0, 8, 0, 3, 0, 0, 1},
                {7, 0, 0, 0, 2, 0, 0, 0, 6},
                {0, 6, 0, 0, 0, 0, 2, 8, 0},
                {0, 0, 0, 4, 1, 9, 0, 0, 5},
                {0, 0, 0, 0, 8, 0, 0, 7, 9}
        };
        if(sudokuSolver(grid, 0, 0)){
            print(grid);
        }else{
            System.out.println("Solution does not exist: ");
        }

    }
}
