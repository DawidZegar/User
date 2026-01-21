import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    private JMenuItem saleItem;
    private JMenuItem reportsItem;
    private JMenuItem usersItem;
    private JLabel statusLabel;

    public MainFrame() {
        setTitle("System Obsługi Sklepu");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        createMenu();
        createStatusBar();
        applyRBAC();
    }

    private void createMenu() {
        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Menu");

        saleItem = new JMenuItem("Sprzedaż");
        reportsItem = new JMenuItem("Raporty");
        usersItem = new JMenuItem("Zarządzanie Użytkownikami");

        menu.add(saleItem);
        menu.add(reportsItem);
        menu.add(usersItem);

        menuBar.add(menu);
        setJMenuBar(menuBar);
    }

    private void createStatusBar() {
        statusLabel = new JLabel();
        statusLabel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        add(statusLabel, BorderLayout.SOUTH);

        User u = Session.getUser();
        statusLabel.setText(
                "Zalogowano jako: " + u.getLogin() + " | Rola: " + u.getRole()
        );
    }

    private void applyRBAC() {
        if (Session.isAdmin()) {
            reportsItem.setEnabled(true);
            usersItem.setVisible(true);
        } else {
            reportsItem.setEnabled(false);
            usersItem.setVisible(false);
        }
    }
}
