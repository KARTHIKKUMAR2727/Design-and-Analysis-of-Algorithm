package ex8;
import java.util.Scanner;

public class NQueensMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        NQueens nq = new NQueens(n);
        nq.solve();
    }
}
class NQueens {
    private int n;

    public NQueens(int n) {
        this.n = n;
    }

    public void solve() {
        int[] board = new int[n];
        placeQueen(board, 0);
    }

    private void placeQueen(int[] board, int row) {
        if (row == n) {
            printSolution(board);
            return;
        }

        for (int col = 0; col < n; col++) {
            if (isSafe(board, row, col)) {
                board[row] = col;
                placeQueen(board, row + 1);
            }
        }
    }

    private boolean isSafe(int[] board, int row, int col) {
        for (int i = 0; i < row; i++) {
            if (board[i] == col || Math.abs(board[i] - col) == Math.abs(i - row)) {
                return false;
            }
        }
        return true;
    }

    private void printSolution(int[] board) {
        for (int i = 0; i < n; i++) {
            System.out.print(board[i] + " ");
        }
        System.out.println();
    }
}