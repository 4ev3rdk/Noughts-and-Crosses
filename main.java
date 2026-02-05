import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        char[][] board = new char[3][3];
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[row].length; col++) {
                board[row][col] = ' ';
            }
        }
        char player = 'X';
        boolean gameOver = false;

        while (!gameOver) {

            printBoard(board);

            System.out.println("Player " + player + " enter : ");
            int row = s.nextInt();
            int col = s.nextInt();

            if(row<0 || row >= board.length || col<0 || col >= board.length) {
                System.out.println("Invalid move. Enter valid position");
                continue;
            }
            if (board[row][col] == ' ') {
                board[row][col] = player;

                gameOver = haveWon(board, player);


                if (gameOver) {
                    System.out.println("Player " + player + "won");
                } else  {
                    if (player == 'X') {
                        player = 'O';
                    } else {
                        player = 'X';
                    }

                }

            } else {
                System.out.println("Invalid move. Enter valid position");
            }
        }

    }

    public static void printBoard(char[][] b) {
        for (int row = 0; row < b.length; row++) {
            for (int col = 0; col < b[row].length; col++) {
                System.out.print(b[row][col] + " | ");
            }
            System.out.println();
        }
    }


    public static boolean haveWon(char[][] b, char player) {
        //for row
        for (int row = 0; row < b.length; row++) {
            if (b[row][0] == player && b[row][1] == player && b[row][2] == player) {
                return true;
            }
        }
        //for coloumr
        for (int col = 0; col < b.length; col++) {
            if (b[0][col] == player && b[1][col] == player && b[2][col] == player) {
                return true;
            }
        }

        //for diagonal
        if(b[0][0] == player && b[1][1] == player && b[2][2] == player ) {
            return true;
        }

        if(b[0][2] == player && b[1][1] == player && b[2][0] == player) {
            return true;
        }
        else {
            return false;
        }
    }
}

