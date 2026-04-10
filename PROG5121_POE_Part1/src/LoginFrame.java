import javax.swing.*;
import java.awt.*;

public class LoginFrame {

    public LoginFrame(Login login) {

        JFrame frame = new JFrame("Login");
        frame.setSize(350, 250);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel uLabel = new JLabel("Username:");
        uLabel.setBounds(30, 50, 100, 25);
        frame.add(uLabel);

        JTextField uField = new JTextField();
        uField.setBounds(130, 50, 150, 25);
        frame.add(uField);

        JLabel pLabel = new JLabel("Password:");
        pLabel.setBounds(30, 90, 100, 25);
        frame.add(pLabel);

        JPasswordField pField = new JPasswordField();
        pField.setBounds(130, 90, 150, 25);
        frame.add(pField);

        JLabel message = new JLabel("");
        message.setBounds(30, 120, 250, 25);
        frame.add(message);

        JButton btn = new JButton("Login");
        btn.setBounds(130, 160, 100, 30);
        frame.add(btn);

        btn.addActionListener(e -> {

            String username = uField.getText();
            String password = new String(pField.getPassword());

            if (login.loginUser(username, password)) {
                frame.dispose();
                new WelcomeFrame(login.getFirstName(), login.getLastName());
            } else {
                message.setText(login.returnLoginStatus(username, password));
                message.setForeground(Color.RED);
            }
        });

        frame.setVisible(true);
    }
}