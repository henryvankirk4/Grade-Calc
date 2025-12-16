import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import java.awt.Color;
import javax.swing.JPanel;
import java.awt.Graphics;
import javax.swing.*;

public class Henrys_Grade_Calculator {

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                createAndShowGUI();
            }
        });
    }

    private static void createAndShowGUI() {
        JFrame frame = new JFrame("Grade Calculator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 400);
        frame.setLocationRelativeTo(null);
        frame.setLayout(null);

        frame.getContentPane().setBackground(new Color(211, 211, 211));

        RectanglePanel mainPanel = new RectanglePanel();
        mainPanel.setBounds(0, 0, 300, 400);
        mainPanel.setOpaque(false);
        mainPanel.setLayout(null);
        frame.add(mainPanel);

        JLabel q1 = new JLabel("Enter Quarter 1 Grades -->");
        q1.setBounds(2, 47, 200, 20);
        mainPanel.add(q1);

        JLabel q2 = new JLabel("Enter Quarter 2 Grades -->");
        q2.setBounds(2, 122, 200, 20);
        mainPanel.add(q2);

        JLabel q3 = new JLabel("Enter Exam Grades -->");
        q3.setBounds(15, 197, 200, 20);
        mainPanel.add(q3);

        JTextField q1Field = new JTextField();
        q1Field.setBounds(200, 47, 50, 20);
        mainPanel.add(q1Field);

        JTextField q2Field = new JTextField();
        q2Field.setBounds(200, 122, 50, 20);
        mainPanel.add(q2Field);

        JTextField q3Field = new JTextField();
        q3Field.setBounds(200, 197, 50, 20);
        mainPanel.add(q3Field);

        JButton calcButton = new JButton("Calculate Grade");
        calcButton.setBounds(50, 275, 200, 45);
        mainPanel.add(calcButton);
        

        calcButton.addActionListener(e -> {
                double qu1 = Double.parseDouble(q1Field.getText());
                double qu2 = Double.parseDouble(q2Field.getText());
                double qu3 = Double.parseDouble(q3Field.getText());

                double finalGrade = qu1 * 0.40 + qu2 * 0.40 + qu3 * 0.20;

                JOptionPane.showMessageDialog(frame,
                        "Your final grade is: " + String.format("%.2f", finalGrade));
        });
        frame.setVisible(true);
    }
}


class RectanglePanel extends JPanel {
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(Color.white);
        g.fillRect(0, 35, 175, 45);
        g.fillRect(0, 110, 175, 45);
        g.fillRect(0, 185, 175, 45);

        g.setColor(Color.black);
        g.drawRect(0, 35, 175, 45);
        g.drawRect(0, 110, 175, 45);
        g.drawRect(0, 185, 175, 45);
    }
}
