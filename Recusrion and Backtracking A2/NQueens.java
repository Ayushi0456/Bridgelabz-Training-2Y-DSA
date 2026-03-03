public class NQueens {

    public static void solveNQueens(int n) {

        int[] board = new int[n];
        boolean[] col = new boolean[n];
        boolean[] diag1 = new boolean[2*n];
        boolean[] diag2 = new boolean[2*n];

        placeQueen(0, n, board, col, diag1, diag2);
    }

    private static boolean placeQueen(int row, int n,
                                      int[] board,
                                      boolean[] col,
                                      boolean[] diag1,
                                      boolean[] diag2) {

        if (row == n) {
            System.out.println("Solution Found:");
            printBoard(board);
            return true;
        }

        for (int c = 0; c < n; c++) {

            if (!col[c] && !diag1[row + c] && !diag2[row - c + n]) {

                board[row] = c;
                col[c] = diag1[row + c] = diag2[row - c + n] = true;

                if (placeQueen(row + 1, n, board, col, diag1, diag2))
                    return true;

                col[c] = diag1[row + c] = diag2[row - c + n] = false;
            }
        }
        return false;
    }

    private static void printBoard(int[] board) {
        int n = board.length;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i] == j)
                    System.out.print("Q ");
                else
                    System.out.print(". ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void main(String[] args) {
        solveNQueens(4);
    }
}
