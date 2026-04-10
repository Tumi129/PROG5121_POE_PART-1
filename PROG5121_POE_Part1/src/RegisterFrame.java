import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RegisterFrame {

    public RegisterFrame(Login login) {

        JFrame frame = new JFrame("Register");
        frame.setSize(450, 400);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel fLabel = new JLabel("First Name:");
        fLabel.setBounds(30, 30, 120, 25);
        frame.add(fLabel);

        JTextField fField = new JTextField();
        fField.setBounds(150, 30, 200, 25);
        frame.add(fField);

        JLabel lLabel = new JLabel("Last Name:");
        lLabel.setBounds(30, 70, 120, 25);
        frame.add(lLabel);

        JTextField lField = new JTextField();
        lField.setBounds(150, 70, 200, 25);
        frame.add(lField);

        JLabel uLabel = new JLabel("Username:");
        uLabel.setBounds(30, 110, 120, 25);
        frame.add(uLabel);

        JTextField uField = new JTextField();
        uField.setBounds(150, 110, 200, 25);
        frame.add(uField);

        JLabel pLabel = new JLabel("Password:");
        pLabel.setBounds(30, 150, 120, 25);
        frame.add(pLabel);

        JPasswordField pField = new JPasswordField();
        pField.setBounds(150, 150, 200, 25);
        frame.add(pField);

        JLabel cLabel = new JLabel("Cell Number:");
        cLabel.setBounds(30, 190, 120, 25);
        frame.add(cLabel);

        JTextField cField = new JTextField();
        cField.setBounds(150, 190, 200, 25);
        frame.add(cField);

        JLabel message = new JLabel("");
        message.setBounds(30, 230, 350, 40);
        frame.add(message);

        JButton btn = new JButton("Register");
        btn.setBounds(150, 300, 120, 30);
        frame.add(btn);

        btn.addActionListener(e -> {

            String result = login.registerUser(
                    fField.getText(),
                    lField.getText(),
                    uField.getText(),
                    new String(pField.getPassword()),
                    cField.getText()
            );

            message.setText("<html>" + result + "</html>");

            if (result.startsWith("Account created")) {
                message.setForeground(Color.GREEN);

                Timer timer = new Timer(1500, ev -> {
                    frame.dispose();
                    new LoginFrame(login);
                });
                timer.setRepeats(false);
                timer.start();

            } else {
                message.setForeground(Color.RED);
            }
        });

        frame.setVisible(true);
    }
}