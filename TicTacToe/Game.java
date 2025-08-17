public class Game {
    private final Player player1;
    private final Player player2;
    private final Board board;
    public Game(Player player1, Player player2) {
        // Logic to start the game
        System.out.println("Starting Tic Tac Toe game...");
        // Additional game setup code can go here
        this.player1= player1;
        this.player2= player2;
        this.board = new Board(); // 3x3 board for Tic Tac Toe
    }
    public void startGame() {
        // Logic to start the game
        System.out.println("Game started between " + player1.getName() + " and " + player2.getName());
        Player currentPlayer = player1; // Start with player 1
        while(true){
            int[] move=player1.getMove(board);
            int row = move[0];
            int col = move[1];
            board.placeMove(row, col, currentPlayer.getSymbol());
            char winner=board.checkWinner();
            if (winner != ' ') {
                System.out.println("Player " + currentPlayer.getName() + " wins!");
                break;
            }else if(board.isFull()){
                System.out.println("The game is a draw!");
                break;
            }
            currentPlayer= (currentPlayer == player1) ? player2 : player1; // Switch players

        }
    }
}
