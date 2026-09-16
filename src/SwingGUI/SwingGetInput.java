package SwingGUI;

import javax.swing.*;
import java.awt.*;

public class SwingGetInput {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Swing 연습");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new FlowLayout());

        JTextField field = new JTextField(15);
        JButton button = new JButton("확인");

        button.addActionListener(e -> {
            String text = field.getText();
            JOptionPane.showMessageDialog(frame, "입력값: " + text);
        });

        panel.add(field);
        panel.add(button);
        frame.add(panel);
        frame.setVisible(true);

    }
}
