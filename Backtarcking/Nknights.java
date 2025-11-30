public class Nknights {
    static int N = 8; // Size of the chessboard

    // Check if (x, y) is a valid move
    public static boolean isSafe(int x, int y, int sol[][]) {
        return (x >= 0 && x < N && y >= 0 && y < N && sol[x][y] == -1);
    }

    // Print the solution
    public static void printSolution(int sol[][]) {
        for (int x = 0; x < N; x++) {
            for (int y = 0; y < N; y++) {
                System.out.print(sol[x][y] + " ");
            }
            System.out.println();
        }
    }

    // Solve the Knight's Tour problem
    public static boolean solveKT() {
        int sol[][] = new int[N][N];

        // Initialize the solution array with -1
        for (int x = 0; x < N; x++) {
            for (int y = 0; y < N; y++) {
                sol[x][y] = -1;
            }
        }

        // Knight's possible moves
        int xMove[] = {2, 1, -1, -2, -2, -1, 1, 2};
        int yMove[] = {1, 2, 2, 1, -1, -2, -2, -1};

        // Start the knight from the first cell
        sol[0][0] = 0;

        // Start the knight's tour
        if (!solveKTUtil(0, 0, 1, sol, xMove, yMove)) {
            System.out.println("Solution does not exist");
            return false;
        } else {
            printSolution(sol);
        }
        return true;
    }

    // Utility function to solve Knight's Tour using backtracking
    public static boolean solveKTUtil(int x, int y, int movei, int sol[][],
                                      int xMove[], int yMove[]) {
        // If all moves are made
        if (movei == N * N) {
            return true;
        }

        // Try all next moves from the current coordinate x, y
        for (int k = 0; k < 8; k++) {
            int next_x = x + xMove[k];
            int next_y = y + yMove[k];
            if (isSafe(next_x, next_y, sol)) {
                sol[next_x][next_y] = movei; // Mark the move
                if (solveKTUtil(next_x, next_y, movei + 1, sol, xMove, yMove)) {
                    return true; // If successful, return true
                } else {
                    sol[next_x][next_y] = -1; // Backtracking
                }
            }
        }
        return false; // Return false if no move is possible
    }

    // Main method
    public static void main(String args[]) {
        solveKT();
    }
}

