import java.util.*;
public class TicTacToe{
    public static void main(String[] args) {
        // Create a Tic Tac Toe game instance
        Scanner scanner = new Scanner(System.in);
        // Create players
        System.out.println("Enter Player 1 name: ");
        String player1Name = scanner.nextLine();
        System.out.println("Enter Player 2 name: ");    
        String player2Name = scanner.nextLine();
        Player player1 = new HumanPlayer(player1Name, 'X',scanner);
        Player player2 = new HumanPlayer(player2Name, 'O',scanner);
        
        // Start the game
        Game game = new Game(player1,player2);
        game.startGame();
        scanner.close();
    }
}