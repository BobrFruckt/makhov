import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class LoginFrame extends JFrame {
    private JTextField loginField;
    private JPasswordField passwordField;

    public LoginFrame() {
        setTitle("Фитнес-клуб - Вход");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(350, 200);
        setLocationRelativeTo(null);
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5,5,5,5);

        JLabel loginLabel = new JLabel("Логин:");
        loginField = new JTextField(15);
        JLabel passwordLabel = new JLabel("Пароль:");
        passwordField = new JPasswordField(15);
        JButton loginBtn = new JButton("Войти");

        gbc.gridx=0; gbc.gridy=0; add(loginLabel, gbc);
        gbc.gridx=1; add(loginField, gbc);
        gbc.gridx=0; gbc.gridy=1; add(passwordLabel, gbc);
        gbc.gridx=1; add(passwordField, gbc);
        gbc.gridx=0; gbc.gridy=2; gbc.gridwidth=2; add(loginBtn, gbc);

        loginBtn.addActionListener(e -> authenticate());
    }

    private void authenticate() {
        String login = loginField.getText().trim();
        String password = new String(passwordField.getPassword());
        if (login.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Введите логин и пароль");
            return;
        }
        try (Connection conn = DatabaseHelper.getConnection()) {
            String sql = "SELECT * FROM users WHERE login = ? AND password = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, login);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                int userId = rs.getInt("id");
                String role = rs.getString("role");
                openMainWindow(role, userId);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Неверный логин или пароль");
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Ошибка БД: " + ex.getMessage());
        }
    }

    private void openMainWindow(String role, int userId) {
        switch (role) {
            case "ADMIN":
                new AdminFrame().setVisible(true);
                break;
            case "TRAINER":
                new TrainerFrame(userId).setVisible(true);
                break;
            case "CLIENT":
                new ClientFrame(userId).setVisible(true);
                break;
            default:
                JOptionPane.showMessageDialog(this, "Неизвестная роль");
        }
    }

    public static void main(String[] args) {
        DatabaseHelper.createTables();
        DatabaseHelper.insertTestData();
        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}