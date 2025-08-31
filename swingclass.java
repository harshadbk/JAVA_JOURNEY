import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class Myframe extends JFrame implements ActionListener {
    public void actionPerformed(ActionEvent e) {
        c.setBackground(Color.GRAY);
        but.setBackground(Color.BLUE);
    }

    Container c;
    JButton but;

    Myframe() {
        c = this.getContentPane();
        c.setLayout(null);
        but = new JButton("click me");
        but.setBounds(100, 100, 100, 100);
        c.add(but);
        but.addActionListener(this);

    }
}

public class swingclass {
    public static void main(String[] args) {

        Myframe frame = new Myframe();
        frame.setTitle("ActionDemo");
        frame.setSize(700, 500);
        frame.setLocation(100, 100);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    }
}
