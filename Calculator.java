import java.awt.*;
import java.awt.event.*;
import java.util.Arrays;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class Calculator {
    int boardWidth = 360;
    int boardheight = 540;

    JFrame frame = new JFrame("Calculator");

    Calculator() {
        frame.setVisible(true);
        frame.setSize(boardWidth, boardHeight);
        frame.setLocationrelativeTo(null);
        frame.setResizable(false);
        frame.setdefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());
    }
}
