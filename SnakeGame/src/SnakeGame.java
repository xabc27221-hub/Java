import javax.swing.JFrame;
public class SnakeGame extends JFrame {

    SnakeGame(){
        
        add(new GamePanel());
        setTitle("Snake Game");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        pack();
        setVisible(true);
        setLocationRelativeTo(null);
    
    }
    

    public static void main(String[] args) throws Exception {
        new SnakeGame();
    }
}
