import java.util.Scanner;

public class Main {
    private static final int SIZE = 9;
    private static int[][] board = new int[SIZE][SIZE];
    private static boolean[][] fixed = new boolean[SIZE][SIZE];

    public static void main(String[] args) {
        loadDefaultBoard();

        Scanner sc = new Scanner(System.in);
        while (true) {
            printBoard();
            System.out.println("Digite linha (0-8), coluna (0-8) e valor (1-9) ou -1 para sair:");
            int row = sc.nextInt();
            if (row == -1) break;
            int col = sc.nextInt();
            int val = sc.nextInt();

            if (fixed[row][col]) {
                System.out.println("⚠️ Esta posição é fixa, não pode ser alterada!");
            } else if (isValidMove(row, col, val)) {
                board[row][col] = val;
                System.out.println("✅ Movimento válido!");
            } else {
                System.out.println("❌ Movimento inválido!");
            }
        }

        sc.close();
    }

    private static void loadDefaultBoard() {
        int[][] preset = {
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

        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                board[i][j] = preset[i][j];
                if (preset[i][j] != 0) fixed[i][j] = true;
            }
        }
    }

    private static void printBoard() {
        System.out.println("╔═══════════════════════════════╗");
        for (int i = 0; i < SIZE; i++) {
            System.out.print("║ ");
            for (int j = 0; j < SIZE; j++) {
                System.out.print((board[i][j] == 0 ? "." : board[i][j]) + " ");
                if ((j + 1) % 3 == 0) System.out.print(" ");
            }
            System.out.println("║");
            if ((i + 1) % 3 == 0) System.out.println("║                               ║");
        }
        System.out.println("╚═══════════════════════════════╝");
    }

    private static boolean isValidMove(int row, int col, int val) {
        for (int i = 0; i < SIZE; i++) {
            if (board[row][i] == val || board[i][col] == val) return false;
        }

        int startRow = (row / 3) * 3;
        int startCol = (col / 3) * 3;
        for (int i = startRow; i < startRow + 3; i++) {
            for (int j = startCol; j < startCol + 3; j++) {
                if (board[i][j] == val) return false;
            }
        }

        return true;
    }
}
