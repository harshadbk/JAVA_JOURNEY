package com.gpm.complex;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class MouseClickFrame extends JFrame {
    public MouseClickFrame() {
        setTitle("Mouse Click Coordinates");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int x = e.getX();
                int y = e.getY();
                JOptionPane.showMessageDialog(null, "Mouse clicked at coordinates: (" + x + ", " + y + ")");
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MouseClickFrame frame = new MouseClickFrame();
            frame.setVisible(true);
        });
    }
}
