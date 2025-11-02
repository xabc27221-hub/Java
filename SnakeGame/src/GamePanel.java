import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;
import javax.sound.sampled.*;
import javax.swing.*;
import javax.swing.Timer;

public class GamePanel extends JPanel implements ActionListener{

    static final int SCREEN_WIDTH = 500;
    static final int SCREEN_HEIGHT = 500;
    static final int UNIT_SIZE = 25;
    static final int GAME_UNITS = (SCREEN_WIDTH*SCREEN_HEIGHT)/UNIT_SIZE;
    final int[] x = new int[GAME_UNITS-20];
    final int[] y = new int[GAME_UNITS-20];
    Sound s = new Sound();
    
    int bobyParts = 4;
    int delay = 120; // speed controller
    int applesEaten;
    int appleX;
    int appleY;
    char direction = 'R';
    boolean running = false;
    Timer timer;
    Random random;
    
    GamePanel(){
        random = new Random();
        this.setBackground(new Color(152,127,176));
        this.setFocusable(true);
        this.setPreferredSize(new Dimension(SCREEN_WIDTH,SCREEN_HEIGHT));
        this.addKeyListener(new MyKeyAdapter());
        startGame();
        s.start();
    }
    
    public void startGame (){
        newApple();
        running = true;
        timer = new Timer(delay, this);
        timer.start();
    }

    public void paintComponent (Graphics g){
        super.paintComponent(g);
        draw(g);
    }

    public void draw(Graphics g){
        if(running){
            g.setColor(Color.red);
            g.fillOval(appleX, appleY, UNIT_SIZE, UNIT_SIZE);

            for(int i =0 ; i<bobyParts; i++){
               if(i == 0){
                   g.setColor(Color.green);
                   g.fillRect(x[i],y[i],UNIT_SIZE,UNIT_SIZE);
                } else {
                   g.setColor(new Color(45,180,0));
                   g.fillRect(x[i],y[i],UNIT_SIZE,UNIT_SIZE);
                }
            }
            g.setColor(new Color(74,53,92));
            g.setFont(new Font("Comic Sans MS",Font.BOLD,16));
            //FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Score: "+applesEaten,5,g.getFont().getSize());
        } else{
            gameOver(g);
        }
    }

    public void newApple(){
        appleX = random.nextInt((int)SCREEN_WIDTH/UNIT_SIZE)*UNIT_SIZE;
        appleY = random.nextInt((int)(SCREEN_HEIGHT/UNIT_SIZE))*UNIT_SIZE;
    }
    

    public void move(){
        for(int i = bobyParts; i>0; i--){
           x[i] = x[i-1];
           y[i] = y[i-1];
        }
        switch (direction) {
            case 'U':
                y[0] = y[0] - UNIT_SIZE;
            break;
            case 'D':
                y[0] = y[0] + UNIT_SIZE;
            break;
            case 'L':
                x[0] = x[0] - UNIT_SIZE;
            break;
            case 'R':
                x[0] = x[0] + UNIT_SIZE;
            break;
        }
        
    }

    public void checkApple(){
        if((x[0] == appleX) && (y[0] == appleY)){
            s.applesound();
            try {
                timer.setDelay(delay -= 7); //speed inc
            } catch (IllegalArgumentException e) {
                running = false;
            }
            bobyParts++; // body size inc
            applesEaten++;
            newApple();
        }
    }

    public void checkcoll (){
        //check if head touches bodyparts
        for(int i = bobyParts; i>0; i--){
            if((x[0] == x[i]) && (y[0] == y[i])){
                running = false;
            }
        }
        //check if head touches left boarder
        if(x[0] < 0){
            running = false;
        }
        //check if head touches right boarder
        if(x[0] > SCREEN_WIDTH){
            running = false;
        }
        // check if head touches top boarder
        if(y[0] < 0){
            running = false;
        }
        // check if head touches bottom boarder
        if(y[0] > SCREEN_HEIGHT){
            running = false;
        }

        if(!running){
            timer.stop();
        }
    }

    public void gameOver(Graphics g){
        // for displaying score
        g.setColor(new Color(153,53,46));
        g.setFont(new Font("Comic Sans MS",Font.BOLD,28));
        FontMetrics metrics1 = getFontMetrics(g.getFont());
        g.drawString("Score: "+applesEaten, (SCREEN_WIDTH-metrics1.stringWidth("Score: "))/2,g.getFont().getSize());
        // for displying GameOver String
        g.setColor(new Color(74,20,135));
        g.setFont(new Font("Times New Roman",Font.BOLD,70));
        FontMetrics metrics = getFontMetrics(g.getFont());
        g.drawString("GAME OVER", (SCREEN_WIDTH-metrics.stringWidth("GAME OVER"))/2, SCREEN_HEIGHT/2);
        // for changing background color
        setBackground(new Color(204,153,204));
        // for restart
        g.setColor(Color.black);
        g.setFont(new Font("Cambria Bold",Font.BOLD,18));
        FontMetrics metrics2 = getFontMetrics(g.getFont());
        g.drawString("Try Again ? Hit Space", (SCREEN_WIDTH-metrics2.stringWidth("Try Again ? Hit Space"))/2,(SCREEN_HEIGHT/2)+60);
        
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(running){
            move();
            checkApple();
            checkcoll();
        }
        repaint();
    }
    
    public class Sound extends Thread{
        @Override
        public void run(){
            File file1 = new File("src\\MainMusic.wav");
            File file2 =  new File("src\\Gameover.wav");
    
            try{AudioInputStream adst1 = AudioSystem.getAudioInputStream(file1);
                AudioInputStream adst2 = AudioSystem.getAudioInputStream(file2);
                Clip clp1 = AudioSystem.getClip();
                Clip clp2 = AudioSystem.getClip();
                clp1.open(adst1);
                clp2.open(adst2);
    
                while (running) {
                    clp1.start();
                }
                clp1.stop();
                clp2.start();
            } catch (Exception e){};
    
        }
        public void applesound(){
            File file = new File("src\\snakeEat.wav");
            try{AudioInputStream adst = AudioSystem.getAudioInputStream(file);
                Clip clp = AudioSystem.getClip();
                clp.open(adst);
                clp.start();
            } catch (Exception e){};
        }
    }


    public class MyKeyAdapter extends KeyAdapter{
        @Override
        public void keyPressed(KeyEvent e){
            switch (e.getKeyCode()) {
                case KeyEvent.VK_LEFT:
                    if(direction != 'R'){
                        direction = 'L';
                    }
                break;
                case KeyEvent.VK_RIGHT:
                    if(direction != 'L'){
                        direction = 'R';
                    }
                break;
                case KeyEvent.VK_UP:
                    if(direction != 'D'){
                        direction = 'U';
                    }
                break;
                case KeyEvent.VK_DOWN:
                    if(direction != 'U'){
                        direction = 'D';
                    }
                break;
                case KeyEvent.VK_SPACE:
                   if(running == false) {
                       new SnakeGame();
                   }
                break;
            }
        }
    }
}
