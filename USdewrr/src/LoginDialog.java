import javax.swing.*;
import java.awt.*;

public class LoginDialog extends JDialog {

    private JTextField loginField;
    private JPasswordField passwordField;

    public LoginDialog(JFrame parent) {
        super(parent, "Logowanie", true);
        setSize(300, 200);
        setLocationRelativeTo(parent);
        setLayout(new GridLayout(3, 2, 10, 10));

        add(new JLabel("Login:"));
        loginField = new JTextField();
        add(loginField);

        add(new JLabel("Hasło:"));
        passwordField = new JPasswordField();
        add(passwordField);

        JButton loginButton = new JButton("Zaloguj");
        loginButton.addActionListener(e -> authenticate());
        add(new JLabel());
        add(loginButton);
    }

    private void authenticate() {
        String login = loginField.getText();
        String password = new String(passwordField.getPassword());


        if (login.equals("admin") && password.equals("admin123")) {
            Session.login(new User("admin", "ADMIN"));
            dispose();
        } else if (login.equals("user") && password.equals("user123")) {
            Session.login(new User("user", "USER"));
            dispose();
        } else {
            JOptionPane.showMessageDialog(this,
                    "Nieprawidłowe dane logowania",
                    "Błąd",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}
