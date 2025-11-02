import java.nio.channels.Pipe.SourceChannel;
import java.rmi.dgc.Lease;
import java.util.Random;
import java.util.Scanner;


public class Tictactoe {
    public static void main(String[] args) {
        char [] [] board ={{' ','|',' ','|',' '},
        {'-','+','-','+','-'},
        {' ','|',' ','|',' '},
        {'-','+','-','+','-'},
        {' ','|',' ','|',' '}};

        printBoard(board);
        Scanner sc = new Scanner(System.in);

        while(true){
            playerturns(board,sc);
            if(gameOver(board)){
                break;
            }
            compturns(board);
            if(gameOver(board)){
                break;
            }
            printBoard(board);
        }  
    }

    public static void printBoard (char [][] board){
        for (char[] row : board) {
            for (char i : row) {
                System.out.print(i);
            }
            System.out.println();
        }
    }

    private static void playerturns(char[][] board,Scanner sc){
        int input;
        while(true){
            System.out.println("Enter your placement (1-9):");
            input = sc.nextInt();
            if(isMoveValid(board, input)){
                break;
            } else {
                System.out.println("Invalid move");
            }
        }
        placeMove(board, input, 'X'); 
    }

    private static void compturns(char[][] board){
        Random ran = new Random();
        int cpupos;
        while(true){
            cpupos = ran.nextInt(9)+1;
            if(isMoveValid(board, cpupos)){
                break;
            }
        }
        System.out.println("CPU chose " + cpupos);
        placeMove(board, cpupos, 'O');
    }

    private static boolean isMoveValid(char [][] board, int pos){
        switch (pos) {
            case 1:
                return (board[0][0] == ' ');
            case 2:
                return (board[0][2] == ' ');
            case 3:
                return (board[0][4] == ' ');
            case 4:
                return (board[2][0] == ' ');
            case 5:
                return (board[2][2] == ' ');
            case 6:
                return (board[2][4] == ' ');
            case 7:
                return (board[4][0] == ' ');
            case 8:
                return (board[4][2] == ' ');
            case 9:
                return (board[4][4] == ' ');
            default : 
            return false;
        }
    }

    private static void placeMove(char[][] board, int pos, char symbol){
        switch (pos) {
            case 1:
                board[0][0] = symbol;
                break;
            case 2:
                board[0][2] = symbol;
                break;
            case 3:
                board[0][4] = symbol;
                break;
            case 4:
                board[2][0] =symbol;
                break;
            case 5:
                board[2][2] = symbol;
                break;
            case 6:
                board[2][4] = symbol;
                break;
            case 7:
                board[4][0] = symbol;
                break;
            case 8:
                board[4][2] =symbol;
                break;
            case 9:
                board[4][4] = symbol;
                break;
            default: System.out.println("invalid placement ");
                break;
        }
    }

    private static boolean winner(char[][] board,char symbol){
        if((board[0][0] == symbol && board[0][2] == symbol && board[0][4] == symbol) ||
           (board[2][0] == symbol && board[2][2] == symbol && board[2][4] == symbol) ||
           (board[4][0] == symbol && board[4][2] == symbol && board[4][4] == symbol) ||

           (board[0][0] == symbol && board[2][0] == symbol && board[4][0] == symbol) ||
           (board[0][2] == symbol && board[2][2] == symbol && board[4][2] == symbol) ||
           (board[0][4] == symbol && board[2][4] == symbol && board[4][4] == symbol) ||

           (board[0][0] == symbol && board[2][2] == symbol && board[4][4] == symbol) ||
           (board[4][0] == symbol && board[2][2] == symbol && board[0][4] == symbol)){
            
            return true;
        }
        return false;
    }

    private static boolean gameOver(char[][] board){
        if(winner(board,'X')){
            printBoard(board);
            System.out.println("Congratulation you won!");
            return true;
        } else if(winner(board, 'O')){
            printBoard(board);
            System.out.println("CPU wins. Sorry!");
            return true;
        }

        
        for(int i =0; i<board.length; i++){
            for(int j =0; j<board.length; j++){
                if(board[i][j] == ' '){
                    return false;
                }
            }
        }
        printBoard(board);
        System.out.println("Its a TIE");
        return true;
    }
}