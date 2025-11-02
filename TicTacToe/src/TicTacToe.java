import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class TicTacToe {
    int boardwidth = 500;
    int boardheight = 550;

    JFrame frame = new JFrame("Tic-Tac-Toe");
    JLabel textLabel = new JLabel();
    JPanel textPanel = new JPanel();
    JPanel boardPanel = new JPanel();

    JButton restart = new JButton();
    JButton [][] board = new JButton[3][3];

    String playerX = "X";
    String playerO = "O";
    String currPlayer = playerX;

    boolean gameOver = false;
    int turns = 0;

    TicTacToe(){
        frame.setVisible(true);
        frame.setSize(boardwidth,boardheight);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        textLabel.setBackground(Color.darkGray);
        textLabel.setForeground(Color.white);
        textLabel.setFont(new Font("Arial" , Font.BOLD, 50));
        textLabel.setHorizontalAlignment(JLabel.CENTER);
        textLabel.setText("Tic-Tac-Toe");
        textLabel.setOpaque(true);

        textPanel.setLayout(new BorderLayout());
        textPanel.add(textLabel);
        frame.add(textPanel,BorderLayout.NORTH);

        boardPanel.setLayout(new GridLayout(3, 3));
        boardPanel.setBackground(Color.darkGray);
        frame.add(boardPanel);

        for(int r =0; r<3; r++){
            for(int c =0; c< 3; c++){
                JButton tile = new JButton();
                board[r][c] = tile;
                boardPanel.add(tile);

                tile.setBackground(Color.darkGray);
                tile.setForeground(Color.white);
                tile.setFont(new Font("Arial",Font.BOLD,120));
                tile.setFocusable(false);


                tile.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        if(gameOver) return;
                        JButton tile = (JButton) e.getSource();
                        if(tile.getText() == "") {
                            tile.setText(currPlayer);
                            turns++;
                            checkWinner();
                            if(!gameOver){
                                currPlayer = currPlayer == playerX ? playerO : playerX;
                                textLabel.setText(currPlayer+"'s turn.");
                            }
                            
                        }
                    }

                });
            }
        }
    }
    void checkWinner(){
        for(int r =0; r<3; r++){
            if(board[r][0].getText() == "") continue;

            if (board[r][0].getText() == board[r][1].getText() &&
               board[r][1].getText() == board[r][2].getText()) {
                for(int i =0; i<3; i++){
                    setWinner(board[r][i]);
                }
                gameOver = true;
                restartpanel();
                return;
            }
        }

        for(int c = 0; c<3;c++){
            if(board[0][c].getText() == "") continue;

            if (board[0][c].getText() == board[1][c].getText() &&
               board[1][c].getText() == board[2][c].getText()) {
                for(int i =0; i<3; i++){
                    setWinner(board[i][c]);
                }
                gameOver = true;
                restartpanel();
                return;
            }
        }

        if (board[0][0].getText() == board[1][1].getText() &&
            board[1][1].getText() == board[2][2].getText() &&
            board[0][0].getText() != ""){
            for(int i =0;i<3;i++){
             setWinner(board[i][i]);
            }
            gameOver = true;
            restartpanel();
            return;
        }

        if (board[0][2].getText() == board[1][1].getText() &&
            board[1][1].getText() == board[2][0].getText() &&
            board[0][2].getText() != ""){
            setWinner(board[0][2]);
            setWinner(board[1][1]);
            setWinner(board[2][0]);
            gameOver = true;
            restartpanel();
            return;
        }

        if(turns == 9){
            for(int i =0; i<3;i++){
                for(int c =0; c<3;c++){
                    setTie(board[i][c]); 
                }
            }
            gameOver = true;
            restartpanel();
        }

    }

    void setWinner(JButton tile){
        tile.setForeground(Color.green);
        tile.setBackground(Color.gray);
        textLabel.setText(currPlayer+" is the Winner!");
    }

    void setTie(JButton tile){
        tile.setForeground(Color.orange);
        tile.setBackground(Color.gray);
        textLabel.setText("Its a TIE!");
        restartpanel();
    }

    void restartpanel(){
        frame.setSize(boardwidth, boardheight+10);
        JPanel reset = new JPanel();
        restart.setText("Play Again");
        restart.setBackground(Color.darkGray);
        restart.setForeground(Color.cyan);
        restart.setFont(new Font("Calibri Light" , Font.BOLD, 20));
        reset.setLayout(new BorderLayout());
        reset.add(restart);
        frame.add(reset,BorderLayout.SOUTH);

        restart.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(gameOver){
                    frame.setSize(boardwidth, boardheight);
                    frame.remove(reset);
                    new TicTacToe();
                }
            } 
        });
    }
}
