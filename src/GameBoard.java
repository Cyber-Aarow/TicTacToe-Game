public class GameBoard{
    private char[][] board = new char[3][3];

    public char[][] getBoard(){
        return board.clone();
    }

    public void setBoard(int y, int x, char playerLetter){
        if(board[y][x] == ' ')
            board[y][x] = playerLetter;
    }
}