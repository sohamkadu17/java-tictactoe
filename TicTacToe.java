
public class TicTacToe {

    public static void main(String[] args) {
        char[][] board = new char[3][3];
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[row].length; col++) {
                board[row][col] = ' ';
            }
        }

        

        display(board);
    }
    private static void display(char[][] board){
        for(int i = 0; i< board.length; i++){
            for(int j = 0; j<board[i].length; j++){
                System.out.print(board[i][j] + " |");
            }
            System.out.println();
        }
    }
}
