package SwingGUI;

import javax.swing.*;
import java.awt.*;

public class SwingLayout {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Swing 연습");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout());

        panel.add(new JButton("첫번째"));
        panel.add(new JButton("두번째"));
        panel.add(new JButton("세번째"));

        frame.add(panel);
        frame.setVisible(true);
    }
}
