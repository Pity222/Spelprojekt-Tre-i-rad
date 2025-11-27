import java.util.Scanner;

public class Main {
    public static void main(String[] args) {



        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println();
            System.out.println("***** Three In Line Start *****");
            System.out.println("The available positions in the game:");


            // Create new Board object (declared here so it is visible to the game loop)
            Board board = new Board();


            // Show the numbered board
            board.printNumbered();

            System.out.println("This game is ready to start!");
            board.printBoard();

            // --- THE GAME (inner loop) --- //
            while (true) {
                Player.player1(board, scanner);
                board.printBoard();
                if (board.isGameOver()) break;

                Player.player2(board, scanner);
                board.printBoard();
                if (board.isGameOver()) break;
            }

            // --- PLAY AGAIN? --- //
            System.out.print("\nDo you want to play again? (yes/no): ");
            String playAgain = scanner.nextLine().trim().toLowerCase();

            if (!playAgain.equals("yes") && !playAgain.equals("y")) {
                System.out.println("Thanks for playing! Goodbye!");
                break;  // Breaks out of the outer while loop and ends the program
            }

            // If the player answers "yes" then the outer loop runs a new round (new Board is created)
        }

        scanner.close();



    }



      }
