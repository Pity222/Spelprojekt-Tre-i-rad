public class Board {


    // Show numbered board at the beginning
    private char[][] board1 = {
            {'1', '2', '3'},
            {'4', '5', '6'},
            {'7', '8', '9'}
    };

    // Empty board for actual game
    private char[][] board={

            {' ', ' ', ' '},
            {' ', ' ', ' '},
            {' ', ' ', ' '}
    };

    // Print the board
    public  void printBoard() {
        System.out.println(board[0][0] + "|" + board[0][1] + "|" + board[0][2]);
        System.out.println("-----");
        System.out.println(board[1][0] + "|" + board[1][1] + "|" + board[1][2]);
        System.out.println("-----");
        System.out.println(board[2][0] + "|" + board[2][1] + "|" + board[2][2]);
        System.out.println();
    }


    // Show numbered board (only once at the beginning)
    public void printNumbered() {
        for (int i = 0; i < 3; i++) {
            System.out.println(board1[i][0] + "|" + board1[i][1] + "|" + board1[i][2]);
            if (i < 2) System.out.println("-----");
        }
        System.out.println();
    }


    // Check if a move is valid (position is empty and 1-9)
    public  boolean isValidMove(int position) {
        return switch (position) {
            case 1 -> board[0][0] == ' ';
            case 2 -> board[0][1] == ' ';
            case 3 -> board[0][2] == ' ';
            case 4 -> board[1][0] == ' ';
            case 5 -> board[1][1] == ' ';
            case 6 -> board[1][2] == ' ';
            case 7 -> board[2][0] == ' ';
            case 8 -> board[2][1] == ' ';
            case 9 -> board[2][2] == ' ';
            default -> false;
        };
    }


    // Check if a player has won
    public  boolean checkWhoWin(char symbol) {
        // Rows
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == symbol && board[i][1] == symbol && board[i][2] == symbol)
                return true;
        }
        // Columns
        for (int i = 0; i < 3; i++) {
            if (board[0][i] == symbol && board[1][i] == symbol && board[2][i] == symbol)
                return true;
        }
        // Diagonals
        if (board[0][0] == symbol && board[1][1] == symbol && board[2][2] == symbol)
            return true;
        if (board[0][2] == symbol && board[1][1] == symbol && board[2][0] == symbol)
            return true;

        return false;
    }

    // if the game is over
    public boolean isGameOver() {
        // Check if X won
        if (checkWhoWin('X')) {
            printBoard();
            System.out.println("Player number 1 wins!!");
            return true;
        }
        // Check if O won
        if (checkWhoWin('O')) {
            printBoard();
            System.out.println("Player number 2 wins!!");
            return true;
        }

        // Check if it's a tie (no empty squares)
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') {
                    return false;   // the game is not over yet
                }
            }
        }
        // If we get here → the board is full and no one won
        printBoard();
        System.out.println("The game is a tie!");
        return true;
    }
    // Place the symbol on the board
    public void placeMove(int position, char symbol) {
        switch (position) {
            case 1 -> board[0][0] = symbol;
            case 2 -> board[0][1] = symbol;
            case 3 -> board[0][2] = symbol;
            case 4 -> board[1][0] = symbol;
            case 5 -> board[1][1] = symbol;
            case 6 -> board[1][2] = symbol;
            case 7 -> board[2][0] = symbol;
            case 8 -> board[2][1] = symbol;
            case 9 -> board[2][2] = symbol;
        }
    }




}
