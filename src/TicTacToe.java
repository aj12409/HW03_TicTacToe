import java.util.Scanner;

public class TicTacToe {
    private static final int ROW = 3;
    private static final int COL = 3;
    private static String[][] board = new String[ROW][COL];

    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        boolean playAgain = true;

        while (playAgain) {
            clearBoard();
            String currentPlayer = "X";
            int moveCount = 0;
            boolean gameOver = false;

            while (!gameOver) {
                display();

                int rowIdx;
                int colIdx;

                do {
                    int rowMove = SafeInput.getRangedInt(console, "Player " + currentPlayer + " enter row", 1, ROW);
                    int colMove = SafeInput.getRangedInt(console, "Player " + currentPlayer + " enter column", 1, COL);

                    rowIdx = rowMove - 1;
                    colIdx = colMove - 1;

                    if (!isValidMove(rowIdx, colIdx)) {
                        System.out.println("That cell is already occupied. Choose an empty cell.");
                    }
                } while (!isValidMove(rowIdx, colIdx));

                board[rowIdx][colIdx] = currentPlayer;
                moveCount++;

                if (moveCount >= 5 && isWin(currentPlayer)) {
                    display();
                    System.out.println("Player " + currentPlayer + " wins!");
                    gameOver = true;
                } else if (moveCount >= 7 && isTie()) {
                    display();
                    System.out.println("The game is a tie!");
                    gameOver = true;
                } else {
                    currentPlayer = currentPlayer.equals("X") ? "O" : "X";
                }
            }

            playAgain = SafeInput.getYNConfirm(console, "Would you like to play again?");
        }

        console.close();
    }

    private static void clearBoard() {
        for (int r = 0; r < ROW; r++) {
            for (int c = 0; c < COL; c++) {
                board[r][c] = " ";
            }
        }
    }

    private static void display() {
        System.out.println("\n  1   2   3");
        for (int r = 0; r < ROW; r++) {
            System.out.print((r + 1) + " ");
            for (int c = 0; c < COL; c++) {
                System.out.print(board[r][c]);
                if (c < COL - 1) {
                    System.out.print(" | ");
                }
            }
            System.out.println();
            if (r < ROW - 1) {
                System.out.println("  ---------");
            }
        }
        System.out.println();
    }

    private static boolean isValidMove(int row, int col) {
        return board[row][col].equals(" ");
    }

    private static boolean isWin(String player) {
        return isRowWin(player) || isColWin(player) || isDiagnalWin(player);
    }

    private static boolean isRowWin(String player) {
        for (int r = 0; r < ROW; r++) {
            boolean win = true;
            for (int c = 0; c < COL; c++) {
                if (!board[r][c].equals(player)) {
                    win = false;
                    break;
                }
            }
            if (win) {
                return true;
            }
        }
        return false;
    }

    private static boolean isColWin(String player) {
        for (int c = 0; c < COL; c++) {
            boolean win = true;
            for (int r = 0; r < ROW; r++) {
                if (!board[r][c].equals(player)) {
                    win = false;
                    break;
                }
            }
            if (win) {
                return true;
            }
        }
        return false;
    }

    private static boolean isDiagnalWin(String player) {
        boolean mainDiag = true;
        boolean antiDiag = true;

        for (int i = 0; i < ROW; i++) {
            if (!board[i][i].equals(player)) {
                mainDiag = false;
            }
            if (!board[i][COL - 1 - i].equals(player)) {
                antiDiag = false;
            }
        }

        return mainDiag || antiDiag;
    }

    private static boolean isTie() {
        boolean hasEmptySpace = false;
        for (int r = 0; r < ROW; r++) {
            for (int c = 0; c < COL; c++) {
                if (board[r][c].equals(" ")) {
                    hasEmptySpace = true;
                    break;
                }
            }
        }
        if (!hasEmptySpace) {
            return true;
        }

        String[][] lines = {
                {board[0][0], board[0][1], board[0][2]},
                {board[1][0], board[1][1], board[1][2]},
                {board[2][0], board[2][1], board[2][2]},
                {board[0][0], board[1][0], board[2][0]},
                {board[0][1], board[1][1], board[2][1]},
                {board[0][2], board[1][2], board[2][2]},
                {board[0][0], board[1][1], board[2][2]},
                {board[0][2], board[1][1], board[2][0]}
        };

        for (String[] line : lines) {
            boolean hasX = false;
            boolean hasO = false;
            for (String cell : line) {
                if (cell.equals("X")) {
                    hasX = true;
                } else if (cell.equals("O")) {
                    hasO = true;
                }
            }
            if (!(hasX && hasO)) {
                return false;
            }
        }

        return true;
    }
}