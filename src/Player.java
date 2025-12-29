import java.util.Scanner;

public class Player  {


    // En hel metod för player1 och player2

    public void makePlayerMove(Board board, Scanner input, char symbol) {
        int playerNumber = (symbol == 'X') ? 1 : 2;

        while (true) {
            System.out.print("Spelare " + playerNumber + " (" + symbol + "): Välj position (1-9): ");
            String inputStr = input.nextLine().trim();

            // Kolla om input är ett nummer mellan 1 och 9
            if (inputStr.matches("[1-9]")) {
                int position = Integer.parseInt(inputStr);

                // Kolla om positionen är ledig
                if (board.isValidMove(position)) {
                    board.placeMove(position, symbol);
                    return;  // Avsluta metoden (istället för break)
                }
            }

            // Om vi kommer hit är draget ogiltigt
            System.out.println("Ogiltigt drag! Position " + inputStr + " är redan tagen eller inte tillåten.");
        }
    }




}
