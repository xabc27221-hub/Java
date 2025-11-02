import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
class MyFrame extends JFrame implements ChangeListener { 
    JSlider s;
    JPanel p1,p2;
    JProgressBar pb;
    int w = 50;

    MyFrame(){
        super("new demo");
        s = new JSlider(JSlider.HORIZONTAL,0,100,50);
        s.setMajorTickSpacing(10);
        s.setMinorTickSpacing(1);
        s.setPaintTicks(true);
        s.setPaintLabels(true);

        pb = new JProgressBar();
        pb.setString("50%");
        pb.setStringPainted(true);
        //pb.setIndeterminate(true);

        p1 = new JPanel() {
            public void paintComponent(Graphics g){
                g.drawOval(200,200,w,w);
            }
        };

        p2 = new JPanel();
        p2.add(pb);

        add(s,BorderLayout.NORTH);
        add(p1,BorderLayout.CENTER);
        add(p2,BorderLayout.SOUTH);

        s.addChangeListener(this);

    }
    public void stateChanged(ChangeEvent e){
        w = s.getValue();
        p1.repaint();
        pb.setString(w+"%");
        pb.setStringPainted(true);
        pb.setValue(w);
    }
}
public class practice2 {

    public static void main(String[] args) {
        MyFrame f = new MyFrame();
        f.setSize(500,500);
        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
  