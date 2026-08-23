
import java.util.Scanner;

public class TicTacToe {

    public static void main(String[] args) {
        char[][] board = new char[3][3];
        Scanner sc = new Scanner(System.in);
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[row].length; col++) {
                board[row][col] = ' ';
            }
        }
        char player = 'X';
        boolean won = false;
        display(board);
        while (!won) {
            System.out.println("Player " + player + " Enter Cord :");
            int row = sc.nextInt();
            int col = sc.nextInt();

            if(col > 2 || row >2 ||board[row][col] != ' ' ){
                System.out.println("Invalid Move, Please Re-enter");
            }else{
            if (player == 'X') {
                board[row][col] = player;
                if (playerWon(board, player)) {
                    won = true;
                    System.out.println("Player X has won");
                    
                }
                player = 'O';
            }else{

                 board[row][col] = player;
                if (playerWon(board, player)) {
                    won = true;
                    System.out.println("Player O has won");
                    
                }
                player = 'X';
            }
            }
        display(board);

        }

        sc.close();
    }

    private static boolean playerWon(char[][] board, char player) {
        if (board[0][0] == player && board[0][1] == player && board[0][2] == player) {
            return true;
        } else if (board[1][0] == player && board[2][0] == player && board[0][0] == player) {
            return true;
        } else if (board[1][1] == player && board[2][2] == player && board[0][0] == player) {
            return true;
        }  else if (board[0][2] == player && board[1][1] == player && board[2][0] == player) {
            return true;
        }else {
            return false;
        }
    }

    private static void display(char[][] board) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                System.out.print(board[i][j] + " |");
            }
            System.out.println();
        }
    }
}
