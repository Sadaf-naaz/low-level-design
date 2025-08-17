public class Board {
    private final int size=3;
    private final char[][] grid;
    public Board(){
    
        this.grid = new char[size][size];
        // Initialize the board with empty spaces
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                grid[i][j] = ' ';
            }
        }
    }
    public Boolean isEmptyCell(int row, int col) {
        // Check if the cell is empty
        return grid[row][col] == ' ';
    }
    public Boolean isValidMove (int row, int col) {
        // Check if the move is valid
        return row >= 0 && row < size && col >= 0 && col < size;
    }
    public void placeMove(int row, int col, char symbol) {
        // Place the player's move on the board
        grid[row][col] = symbol;
    }
    public char checkWinner(){
        for(int i=0;i<size;i++){
            if(grid[i][0]!= ' ' && grid[i][0] == grid[i][1] && grid[i][1] == grid[i][2]){
                return grid[i][0];
            }
        }
        for(int j=0;j<size;j++){
            if(grid[0][j]!= ' ' && grid[0][j] == grid[1][j] && grid[1][j] == grid[2][j]){
                return grid[0][j];
            }
        }
        if(grid[0][0]!= ' ' && grid[0][0] == grid[1][1] && grid[1][1] == grid[2][2]){
            return grid[0][0];
        }
        if(grid[0][2]!= ' ' && grid[0][2] == grid[1][1] && grid[1][1] == grid[2][0]){
            return grid[0][2];
        }
        return ' ';
    }

    public Boolean isFull(){
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                if(grid[i][j]==' ')return false;
            }
        }
        return true;
    }
}
