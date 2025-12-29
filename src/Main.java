import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        // Skapa två separata spelare utanför loopen (en gång)
        Player player1 = new Player();
        Player player2 = new Player();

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


            // --- SPELET (inre loopen) ---
            while (true) {
                // Spelare 1 (X)
                player1.makePlayerMove(board, scanner, 'X');
                board.printBoard();

                if (board.isGameOver()) {
                    break;  // Avsluta om någon vann eller det blev oavgjort
                }

                // Spelare 2 (O)
                player2.makePlayerMove(board, scanner, 'O');
                board.printBoard();

                if (board.isGameOver()) {
                    break;
                }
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
