import javax.swing.*;
import java.awt.*;

public class WelcomeFrame {

    public WelcomeFrame(String firstName, String lastName) {

        JFrame frame = new JFrame("Welcome");
        frame.setSize(400, 200);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel label = new JLabel(
            "<html><center>Welcome " + firstName + ", " + lastName +
            "<br>It is great to see you again.</center></html>"
        );

        label.setBounds(50, 50, 300, 60);
        label.setHorizontalAlignment(SwingConstants.CENTER);
        frame.add(label);

        frame.setVisible(true);
    }
}