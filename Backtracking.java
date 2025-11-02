import java.util.ArrayList;
import java.util.List;

public class Backtracking {

    public static boolean isSafe(int row, int col, char[][] board){
        //horizontal
        for(int j=0;j<board.length;j++){
            if(board[row][j] == 'Q'){
                return false;
            }
        }
        // vertical
        for(int i=0;i<board.length;i++){
            if(board[i][col] == 'Q'){
                return false;
            }
        }
        // upper left
        for(int i = row , j= col;i>=0 && j>=0; i--,j--){
            if(board[i][j] == 'Q'){
                return false;
            }  
        }
        //upper right
        for(int i = row , j= col;i>=0 && j<board.length; i--,j++){
            if(board[i][j] == 'Q'){
                return false;
            }  
        }
        //lower left
        for(int i = row , j= col;i<board.length && j>=0; i++,j--){
            if(board[i][j] == 'Q'){
                return false;
            }  
        }
        //lower right
        for(int i = row , j= col;i<board.length && j<board.length; i++,j++){
            if(board[i][j] == 'Q'){
                return false;
            }  
        }
        return true;
    }

    public static void saveBoard(char[][] board,List<List<String>> allboards){ // to get ans
        String row = "";
        List<String> newBoard = new ArrayList<>();

        for(int i= 0;i<board.length;i++){
            row ="";
            for(int j=0; j<board.length; j++){
                if(board[i][j] == 'Q'){
                    row += 'Q';
                } else{
                    row += '.';
                }
            } newBoard.add(row);
        } allboards.add(newBoard);
    }

    public static void helper (char[][] board,List<List<String>> allboards,int col){ 
        if(col == board.length){
            saveBoard(board,allboards);
            return;
        }

        for(int row = 0; row<board.length;row++){
            if(isSafe( row, col,board) == true){
                board[row][col] = 'Q';
                helper(board, allboards, col+1);
                board[row][col] = '.';
                
            }
        }
    }

    public static List<List<String>> solveNQueen(int n){   // to print ans in list
        List<List<String>> allboards = new ArrayList<>();
        char [][] board = new char[n][n];

        helper(board, allboards, 0);
        return allboards;   
    }
    public static void main(String args[]){ // to get output
        System.out.println(solveNQueen(4));
    }
}