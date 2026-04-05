import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class TrainerFrame extends JFrame {
    private int trainerId;
    private JTable workoutsTable, plansTable;
    private DefaultTableModel workoutsModel, plansModel;

    public TrainerFrame(int trainerId) {
        this.trainerId = trainerId;
        setTitle("Фитнес-клуб - Тренер");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Моё расписание", createWorkoutsPanel());
        tabs.addTab("Планы клиентов", createPlansPanel());
        add(tabs);
        loadWorkouts();
        loadPlans();
    }

    private JPanel createWorkoutsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        workoutsModel = new DefaultTableModel(new String[]{"ID", "Клиент", "Дата/время", "Длительность"}, 0);
        workoutsTable = new JTable(workoutsModel);
        panel.add(new JScrollPane(workoutsTable), BorderLayout.CENTER);
        JPanel btnPanel = new JPanel();
        JButton addBtn = new JButton("Добавить тренировку");
        JButton editBtn = new JButton("Редактировать");
        JButton deleteBtn = new JButton("Удалить");
        btnPanel.add(addBtn); btnPanel.add(editBtn); btnPanel.add(deleteBtn);
        panel.add(btnPanel, BorderLayout.SOUTH);
        addBtn.addActionListener(e -> addWorkout());
        editBtn.addActionListener(e -> editWorkout());
        deleteBtn.addActionListener(e -> deleteWorkout());
        return panel;
    }

    private void loadWorkouts() {
        workoutsModel.setRowCount(0);
        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                     "SELECT w.id, c.name, w.date_time, w.duration FROM workouts w JOIN clients c ON w.client_id = c.id WHERE w.trainer_id = ?")) {
            ps.setInt(1, trainerId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                workoutsModel.addRow(new Object[]{rs.getInt("id"), rs.getString("name"), rs.getString("date_time"), rs.getInt("duration")});
            }
        } catch (SQLException ex) { JOptionPane.showMessageDialog(this, ex.getMessage()); }
    }

    private void addWorkout() {
        JComboBox<String> clientsCombo = new JComboBox<>();
        try (Connection conn = DatabaseHelper.getConnection(); Statement st = conn.createStatement(); ResultSet rs = st.executeQuery("SELECT id, name FROM clients")) {
            while (rs.next()) clientsCombo.addItem(rs.getInt("id") + " - " + rs.getString("name"));
        } catch (SQLException ex) { JOptionPane.showMessageDialog(this, ex.getMessage()); return; }
        JTextField dtField = new JTextField("2025-03-05 15:00");
        JTextField durField = new JTextField("60");
        Object[] msg = {"Клиент:", clientsCombo, "Дата/время:", dtField, "Длительность (мин):", durField};
        if (JOptionPane.showConfirmDialog(this, msg, "Добавить", JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
            int clientId = Integer.parseInt(clientsCombo.getSelectedItem().toString().split(" - ")[0]);
            try (Connection conn = DatabaseHelper.getConnection();
                 PreparedStatement ps = conn.prepareStatement("INSERT INTO workouts (client_id, trainer_id, date_time, duration) VALUES (?,?,?,?)")) {
                ps.setInt(1, clientId);
                ps.setInt(2, trainerId);
                ps.setString(3, dtField.getText());
                ps.setInt(4, Integer.parseInt(durField.getText()));
                ps.executeUpdate();
                loadWorkouts();
            } catch (SQLException ex) { JOptionPane.showMessageDialog(this, ex.getMessage()); }
        }
    }

    private void editWorkout() { /* упрощённо */ }
    private void deleteWorkout() { /* упрощённо */ }

    private JPanel createPlansPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        plansModel = new DefaultTableModel(new String[]{"Клиент", "Упражнение", "Подходы", "Повторения", "Прогресс"}, 0);
        plansTable = new JTable(plansModel);
        panel.add(new JScrollPane(plansTable), BorderLayout.CENTER);
        JButton addBtn = new JButton("Добавить/Изменить план");
        addBtn.addActionListener(e -> addOrEditPlan());
        panel.add(addBtn, BorderLayout.SOUTH);
        return panel;
    }

    private void loadPlans() {
        plansModel.setRowCount(0);
        try (Connection conn = DatabaseHelper.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(
                     "SELECT c.name, ep.exercise_name, ep.sets, ep.repetitions, ep.progress " +
                             "FROM exercise_plans ep JOIN clients c ON ep.client_id = c.id")) {
            while (rs.next()) {
                plansModel.addRow(new Object[]{rs.getString("name"), rs.getString("exercise_name"), rs.getInt("sets"), rs.getInt("repetitions"), rs.getString("progress")});
            }
        } catch (SQLException ex) { JOptionPane.showMessageDialog(this, ex.getMessage()); }
    }

    private void addOrEditPlan() {
        JComboBox<String> clientsCombo = new JComboBox<>();
        try (Connection conn = DatabaseHelper.getConnection(); Statement st = conn.createStatement(); ResultSet rs = st.executeQuery("SELECT id, name FROM clients")) {
            while (rs.next()) clientsCombo.addItem(rs.getInt("id") + " - " + rs.getString("name"));
        } catch (SQLException ex) { JOptionPane.showMessageDialog(this, ex.getMessage()); return; }
        JTextField exerciseField = new JTextField();
        JTextField setsField = new JTextField();
        JTextField repsField = new JTextField();
        JTextField progressField = new JTextField();
        Object[] msg = {"Клиент:", clientsCombo, "Упражнение:", exerciseField, "Подходы:", setsField, "Повторения:", repsField, "Прогресс:", progressField};
        if (JOptionPane.showConfirmDialog(this, msg, "План", JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
            int clientId = Integer.parseInt(clientsCombo.getSelectedItem().toString().split(" - ")[0]);
            try (Connection conn = DatabaseHelper.getConnection();
                 PreparedStatement ps = conn.prepareStatement("INSERT INTO exercise_plans (client_id, exercise_name, sets, repetitions, progress) VALUES (?,?,?,?,?)")) {
                ps.setInt(1, clientId);
                ps.setString(2, exerciseField.getText());
                ps.setInt(3, Integer.parseInt(setsField.getText()));
                ps.setInt(4, Integer.parseInt(repsField.getText()));
                ps.setString(5, progressField.getText());
                ps.executeUpdate();
                loadPlans();
            } catch (SQLException | NumberFormatException ex) { JOptionPane.showMessageDialog(this, "Ошибка: " + ex.getMessage()); }
        }
    }
}