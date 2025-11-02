import java.awt.*;
import java.awt.event.*;
class MyFrame1 extends Frame implements Runnable {
    int x,y,tx,ty;
    public MyFrame1() {
        super("Animation Demo");
        x=y= 100;
        tx=ty=1;
        Thread t = new Thread(this);
        t.start();
    }
    public void paint(Graphics g){
        g.setColor(new Color(153,0,76));
        g.fillOval(x, y, 40, 40);

    }
    public void run(){
        while (true) {
            x += tx;
            y += ty;
            if(x<5 || x>450){
                tx *= -1;
            }
            if(y<30 || y>400){
                ty *= -1;
            }
            repaint();
            try{Thread.sleep(2);} catch(Exception e){}
        }
    }
}
public class Animation {
    public static void main(String[] args) {
        MyFrame1 m = new MyFrame1();
        m.setBackground(new Color(79, 45, 179));
        m.setSize(500,450);
        m.setVisible(true);
    }
}