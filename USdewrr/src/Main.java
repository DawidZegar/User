import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame temp = new JFrame();
            LoginDialog login = new LoginDialog(temp);
            login.setVisible(true);

            if (Session.getUser() != null) {
                new MainFrame().setVisible(true);
            } else {
                System.exit(0);
            }
        });
    }
}
