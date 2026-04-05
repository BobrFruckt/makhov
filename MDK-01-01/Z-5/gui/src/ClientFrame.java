import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class ClientFrame extends JFrame {
    private int userId;
    private int clientId;
    private JTable workoutsTable, plansTable;
    private DefaultTableModel workoutsModel, plansModel;

    public ClientFrame(int userId) {
        this.userId = userId;
        // Получаем client_id
        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT id FROM clients WHERE user_id = ?")) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) this.clientId = rs.getInt("id");
        } catch (SQLException ex) { JOptionPane.showMessageDialog(this, ex.getMessage()); }
        setTitle("Фитнес-клуб - Клиент");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 500);
        setLocationRelativeTo(null);
        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Мои тренировки", createWorkoutsPanel());
        tabs.addTab("Мой план тренировок", createPlansPanel());
        add(tabs);
        loadWorkouts();
        loadPlans();
    }

    private JPanel createWorkoutsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        workoutsModel = new DefaultTableModel(new String[]{"Дата/время", "Длительность", "Тренер"}, 0);
        workoutsTable = new JTable(workoutsModel);
        panel.add(new JScrollPane(workoutsTable), BorderLayout.CENTER);
        return panel;
    }

    private void loadWorkouts() {
        workoutsModel.setRowCount(0);
        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                     "SELECT w.date_time, w.duration, u.login FROM workouts w JOIN users u ON w.trainer_id = u.id WHERE w.client_id = ?")) {
            ps.setInt(1, clientId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                workoutsModel.addRow(new Object[]{rs.getString("date_time"), rs.getInt("duration"), rs.getString("login")});
            }
        } catch (SQLException ex) { JOptionPane.showMessageDialog(this, ex.getMessage()); }
    }

    private JPanel createPlansPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        plansModel = new DefaultTableModel(new String[]{"Упражнение", "Подходы", "Повторения", "Прогресс"}, 0);
        plansTable = new JTable(plansModel);
        panel.add(new JScrollPane(plansTable), BorderLayout.CENTER);
        return panel;
    }

    private void loadPlans() {
        plansModel.setRowCount(0);
        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT exercise_name, sets, repetitions, progress FROM exercise_plans WHERE client_id = ?")) {
            ps.setInt(1, clientId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                plansModel.addRow(new Object[]{rs.getString("exercise_name"), rs.getInt("sets"), rs.getInt("repetitions"), rs.getString("progress")});
            }
        } catch (SQLException ex) { JOptionPane.showMessageDialog(this, ex.getMessage()); }
    }
}