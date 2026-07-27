import java.awt.*;
import java.awt.event.*;
import java.util.Arrays;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class Calculator {
    int boardWidth = 360;
    int boardheight = 540;

    Color customLightGray = new Color(212, 212, 210);
    Color customdarkGray = new Color(80, 80, 80);
    Color customBlack = new Color(28, 28, 28);
    Color customOrange = new Color(255, 149, 0);


    JFrame frame = new JFrame("Calculator");
    JLabel displayLabel = new JLabel();
    JPanel displayPanel = new JPanel();

    Calculator() {
        frame.setVisible(true);
        frame.setSize(boardWidth, boardHeight);
        frame.setLocationrelativeTo(null);
        frame.setResizable(false);
        frame.setdefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        displayLabel.setBackground(customBlack);
        displaylabel.setForeground(Color.white);
     displaylabel.setFont(new Font("Times New Roman", Font.PLAIN, 80));

    }
}
