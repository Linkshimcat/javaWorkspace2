package SwingGUI;

import javax.swing.*;

public class SwingButtonClickEvent {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Swing 연습");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JButton button = new JButton("눌러봐");
        button.addActionListener(e -> {
            JOptionPane.showMessageDialog(frame, "버튼이 눌렸습니다!");
        });

        frame.add(button);
        frame.setVisible(true);
    }
}
