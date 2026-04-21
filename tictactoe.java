public class tictactoe {

    // Switch player
    public static char switchPlayer(char current) {
        return (current == 'X') ? 'O' : 'X';
    }

    // Dummy win check (replace with UC9 logic later)
    public static boolean checkWin(char[][] board) {
        return false;
    }

    // Check draw
    public static boolean isBoardFull(char[][] board) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == '-') {
                    return false;
                }
            }
        }
        return true;
    }

    // Print board
    public static void printBoard(char[][] board) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        char[][] board = {
            {'-', '-', '-'},
            {'-', '-', '-'},
            {'-', '-', '-'}
        };

        char currentPlayer = 'X';
        boolean gameOver = false;

        while (!gameOver) {

            System.out.println("Current Player: " + currentPlayer);

            // 👉 Here you will call:
            // - user move OR computer move
            // (integration from UC3 & UC7)

            // TEMP: placing dummy move for demo
            board[0][0] = currentPlayer;

            printBoard(board);

            // Check win
            if (checkWin(board)) {
                System.out.println("Player " + currentPlayer + " wins!");
                gameOver = true;
            }
            // Check draw
            else if (isBoardFull(board)) {
                System.out.println("It's a draw!");
                gameOver = true;
            }
            // Switch turn
            else {
                currentPlayer = switchPlayer(currentPlayer);
            }

            // Break to avoid infinite loop in demo
            break;
        }
    }
}