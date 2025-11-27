import java.util.Scanner;

public class Player  {


    // Player 1 move
    public static void player1(Board board, Scanner input) {
        while (true) {
            System.out.println("Player number 1 (X): Choose your position (1-9):");
            String userInput = input.nextLine().trim();

            if (userInput.matches("[1-9]") && board.isValidMove(Integer.parseInt(userInput))) {
                board.placeMove(Integer.parseInt(userInput), 'X');
                break;
            } else {
                System.out.println("Invalid move! Position " + userInput + " is already taken or not valid.");
            }
        }
    }

    // Player 2 move
    public static void player2(Board board, Scanner input) {
        while (true) {
            System.out.println("Player number 2 (O): Choose your position (1-9):");
            String userInput = input.nextLine().trim();


            if (userInput.matches("[1-9]") && board.isValidMove(Integer.parseInt(userInput))) {
                board.placeMove(Integer.parseInt(userInput), 'O');
                break;
            } else {
                System.out.println("Invalid move! Position " + userInput + " is already taken or not valid.");
            }
        }


    }


}
