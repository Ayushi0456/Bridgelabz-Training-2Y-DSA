public class NQueens {
    static int N = 8;

    public static void main(String[] args) {
        int[] board = new int[N]; 
        boolean[] cols = new boolean[N];
        boolean[] diag1 = new boolean[2 * N];
        boolean[] diag2 = new boolean[2 * N];

        solve(0, board, cols, diag1, diag2);
    }

    static boolean solve(int row, int[] board, boolean[] cols, boolean[] diag1, boolean[] diag2) {
        if (row == N) {
            print(board);
            return true; 
        }

        for (int col = 0; col < N; col++) {
            if (!cols[col] && !diag1[row + col] && !diag2[row - col + N]) {

                board[row] = col;
                cols[col] = diag1[row + col] = diag2[row - col + N] = true;

                if (solve(row + 1, board, cols, diag1, diag2))
                    return true;

                cols[col] = diag1[row + col] = diag2[row - col + N] = false;
            }
        }
        return false;
    }

    static void print(int[] board) {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (board[i] == j) System.out.print("Q ");
                else System.out.print(". ");
            }
            System.out.println();
        }
    }
}
