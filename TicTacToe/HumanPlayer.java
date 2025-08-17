import java.util.Scanner;
public class HumanPlayer extends Player {
    private final Scanner scanner;
    public HumanPlayer(String name, char symbol, Scanner scanner){
        super(name, symbol);
        this.scanner = scanner;

    }
    public int[] getMove(Board board) {
        while(true){
            try{
                System.out.println("Enter your move (row): ");
                int row=scanner.nextInt();
                System.out.println("Enter your move (column): ");
                int col=scanner.nextInt();
                // Validate the move
                if(!board.isValidMove(row,col)){
                    System.out.println("Invalid move. Try again.");
                    continue;
                }
                if(!board.isEmptyCell(row,col)){
                    System.out.println("Cell is already occupied. Try again.");
                    continue;       
                }
                return new int[]{row, col};
            }catch (NumberFormatException e) {
                System.out.println("Invalid input. Try again.");
            }
            
        }
        


    }
    
}
