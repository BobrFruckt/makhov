import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.util.Vector;

public class AdminFrame extends JFrame {
    private JTabbedPane tabbedPane;
    private JTable clientsTable, workoutsTable, plansTable;
    private DefaultTableModel clientsModel, workoutsModel, plansModel;

    public AdminFrame() {
        setTitle("Фитнес-клуб - Администратор");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);

        tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Клиенты", createClientsPanel());
        tabbedPane.addTab("Расписание", createWorkoutsPanel());
        tabbedPane.addTab("Планы тренировок", createPlansPanel());
        tabbedPane.addTab("Отчёт о посещаемости", createReportPanel());

        add(tabbedPane);
        loadClients();
        loadWorkouts();
        loadPlans();
    }

    private JPanel createClientsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        clientsModel = new DefaultTableModel(new String[]{"ID", "Имя", "Возраст", "Пол", "Телефон"}, 0);
        clientsTable = new JTable(clientsModel);
        panel.add(new JScrollPane(clientsTable), BorderLayout.CENTER);
        JPanel btnPanel = new JPanel();
        JButton addBtn = new JButton("Добавить клиента");
        JButton editBtn = new JButton("Редактировать");
        JButton deleteBtn = new JButton("Удалить");
        btnPanel.add(addBtn); btnPanel.add(editBtn); btnPanel.add(deleteBtn);
        panel.add(btnPanel, BorderLayout.SOUTH);

        addBtn.addActionListener(e -> addClient());
        editBtn.addActionListener(e -> editClient());
        deleteBtn.addActionListener(e -> deleteClient());
        return panel;
    }

    private void loadClients() {
        clientsModel.setRowCount(0);
        try (Connection conn = DatabaseHelper.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM clients")) {
            while (rs.next()) {
                clientsModel.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("gender"),
                        rs.getString("phone")
                });
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Ошибка загрузки клиентов: " + ex.getMessage());
        }
    }

    private void addClient() {
        String name = JOptionPane.showInputDialog(this, "Имя:");
        if (name == null) return;
        int age = Integer.parseInt(JOptionPane.showInputDialog("Возраст:"));
        String gender = JOptionPane.showInputDialog("Пол (М/Ж):");
        String phone = JOptionPane.showInputDialog("Телефон:");
        try (Connection conn = DatabaseHelper.getConnection()) {
            // Сначала создаём пользователя с ролью CLIENT
            String userSql = "INSERT INTO users (login, password, role) VALUES (?, ?, 'CLIENT')";
            PreparedStatement ps = conn.prepareStatement(userSql, Statement.RETURN_GENERATED_KEYS);
            String login = "client_" + System.currentTimeMillis();
            ps.setString(1, login);
            ps.setString(2, "password");
            ps.executeUpdate();
            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) {
                int userId = keys.getInt(1);
                String clientSql = "INSERT INTO clients (user_id, name, age, gender, phone) VALUES (?, ?, ?, ?, ?)";
                PreparedStatement cp = conn.prepareStatement(clientSql);
                cp.setInt(1, userId);
                cp.setString(2, name);
                cp.setInt(3, age);
                cp.setString(4, gender);
                cp.setString(5, phone);
                cp.executeUpdate();
            }
            loadClients();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Ошибка добавления: " + ex.getMessage());
        }
    }

    private void editClient() {
        int row = clientsTable.getSelectedRow();
        if (row == -1) { JOptionPane.showMessageDialog(this, "Выберите клиента"); return; }
        int id = (int) clientsModel.getValueAt(row, 0);
        String newName = JOptionPane.showInputDialog("Новое имя:", clientsModel.getValueAt(row, 1));
        if (newName == null) return;
        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement("UPDATE clients SET name=? WHERE id=?")) {
            ps.setString(1, newName);
            ps.setInt(2, id);
            ps.executeUpdate();
            loadClients();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Ошибка обновления: " + ex.getMessage());
        }
    }

    private void deleteClient() {
        int row = clientsTable.getSelectedRow();
        if (row == -1) return;
        int id = (int) clientsModel.getValueAt(row, 0);
        int confirm = JOptionPane.showConfirmDialog(this, "Удалить клиента?", "Подтверждение", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try (Connection conn = DatabaseHelper.getConnection();
                 PreparedStatement ps = conn.prepareStatement("DELETE FROM clients WHERE id=?")) {
                ps.setInt(1, id);
                ps.executeUpdate();
                loadClients();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Ошибка удаления: " + ex.getMessage());
            }
        }
    }

    private JPanel createWorkoutsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        workoutsModel = new DefaultTableModel(new String[]{"ID", "Клиент", "Тренер", "Дата/время", "Длительность"}, 0);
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
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(
                     "SELECT w.id, c.name as client_name, u.login as trainer_name, w.date_time, w.duration " +
                             "FROM workouts w JOIN clients c ON w.client_id = c.id " +
                             "JOIN users u ON w.trainer_id = u.id")) {
            while (rs.next()) {
                workoutsModel.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("client_name"),
                        rs.getString("trainer_name"),
                        rs.getString("date_time"),
                        rs.getInt("duration")
                });
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Ошибка загрузки расписания: " + ex.getMessage());
        }
    }

    private void addWorkout() {
        // Упрощённо: выбираем клиента и тренера из списков
        JComboBox<String> clientsCombo = new JComboBox<>();
        JComboBox<String> trainersCombo = new JComboBox<>();
        try (Connection conn = DatabaseHelper.getConnection()) {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT id, name FROM clients");
            while (rs.next()) clientsCombo.addItem(rs.getInt("id") + " - " + rs.getString("name"));
            rs = st.executeQuery("SELECT id, login FROM users WHERE role='TRAINER'");
            while (rs.next()) trainersCombo.addItem(rs.getInt("id") + " - " + rs.getString("login"));
        } catch (SQLException ex) { JOptionPane.showMessageDialog(this, ex.getMessage()); return; }
        JTextField dateTimeField = new JTextField("2025-03-01 10:00");
        JTextField durationField = new JTextField("60");
        Object[] msg = {"Клиент:", clientsCombo, "Тренер:", trainersCombo, "Дата/время:", dateTimeField, "Длительность (мин):", durationField};
        int opt = JOptionPane.showConfirmDialog(this, msg, "Добавить тренировку", JOptionPane.OK_CANCEL_OPTION);
        if (opt == JOptionPane.OK_OPTION) {
            int clientId = Integer.parseInt(clientsCombo.getSelectedItem().toString().split(" - ")[0]);
            int trainerId = Integer.parseInt(trainersCombo.getSelectedItem().toString().split(" - ")[0]);
            String dt = dateTimeField.getText();
            int dur = Integer.parseInt(durationField.getText());
            try (Connection conn = DatabaseHelper.getConnection();
                 PreparedStatement ps = conn.prepareStatement("INSERT INTO workouts (client_id, trainer_id, date_time, duration) VALUES (?,?,?,?)")) {
                ps.setInt(1, clientId);
                ps.setInt(2, trainerId);
                ps.setString(3, dt);
                ps.setInt(4, dur);
                ps.executeUpdate();
                loadWorkouts();
            } catch (SQLException ex) { JOptionPane.showMessageDialog(this, "Ошибка: " + ex.getMessage()); }
        }
    }

    private void editWorkout() { /* аналогично, для краткости опущен */ }
    private void deleteWorkout() { /* аналогично */ }

    private JPanel createPlansPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        plansModel = new DefaultTableModel(new String[]{"ID", "Клиент", "Упражнение", "Подходы", "Повторения", "Прогресс"}, 0);
        plansTable = new JTable(plansModel);
        panel.add(new JScrollPane(plansTable), BorderLayout.CENTER);
        JPanel btnPanel = new JPanel();
        JButton addBtn = new JButton("Добавить упражнение");
        JButton editBtn = new JButton("Редактировать");
        JButton deleteBtn = new JButton("Удалить");
        btnPanel.add(addBtn); btnPanel.add(editBtn); btnPanel.add(deleteBtn);
        panel.add(btnPanel, BorderLayout.SOUTH);
        addBtn.addActionListener(e -> addPlan());
        editBtn.addActionListener(e -> editPlan());
        deleteBtn.addActionListener(e -> deletePlan());
        return panel;
    }

    private void loadPlans() {
        plansModel.setRowCount(0);
        try (Connection conn = DatabaseHelper.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(
                     "SELECT ep.id, c.name, ep.exercise_name, ep.sets, ep.repetitions, ep.progress " +
                             "FROM exercise_plans ep JOIN clients c ON ep.client_id = c.id")) {
            while (rs.next()) {
                plansModel.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("exercise_name"),
                        rs.getInt("sets"),
                        rs.getInt("repetitions"),
                        rs.getString("progress")
                });
            }
        } catch (SQLException ex) { JOptionPane.showMessageDialog(this, "Ошибка: " + ex.getMessage()); }
    }

    private void addPlan() {
        JComboBox<String> clientsCombo = new JComboBox<>();
        try (Connection conn = DatabaseHelper.getConnection(); Statement st = conn.createStatement(); ResultSet rs = st.executeQuery("SELECT id, name FROM clients")) {
            while (rs.next()) clientsCombo.addItem(rs.getInt("id") + " - " + rs.getString("name"));
        } catch (SQLException ex) { JOptionPane.showMessageDialog(this, ex.getMessage()); return; }
        JTextField exerciseField = new JTextField("Жим лёжа");
        JTextField setsField = new JTextField("3");
        JTextField repsField = new JTextField("10");
        JTextField progressField = new JTextField("Начальный");
        Object[] msg = {"Клиент:", clientsCombo, "Упражнение:", exerciseField, "Подходы:", setsField, "Повторения:", repsField, "Прогресс:", progressField};
        if (JOptionPane.showConfirmDialog(this, msg, "Добавить план", JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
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

    private void editPlan() { /* пропущено для краткости */ }
    private void deletePlan() { /* пропущено */ }

    private JPanel createReportPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        JTextArea reportArea = new JTextArea();
        reportArea.setEditable(false);
        JButton generateBtn = new JButton("Сгенерировать отчёт о посещаемости");
        generateBtn.addActionListener(e -> {
            StringBuilder sb = new StringBuilder("Отчёт о посещаемости клиентов:\n");
            try (Connection conn = DatabaseHelper.getConnection();
                 Statement st = conn.createStatement();
                 ResultSet rs = st.executeQuery("SELECT c.name, COUNT(a.id) as total_visits FROM clients c LEFT JOIN attendance a ON c.id = a.client_id AND a.status='PRESENT' GROUP BY c.id")) {
                while (rs.next()) {
                    sb.append(rs.getString("name")).append(" - посещений: ").append(rs.getInt("total_visits")).append("\n");
                }
            } catch (SQLException ex) { sb.append("Ошибка: ").append(ex.getMessage()); }
            reportArea.setText(sb.toString());
        });
        panel.add(generateBtn, BorderLayout.NORTH);
        panel.add(new JScrollPane(reportArea), BorderLayout.CENTER);
        return panel;
    }
}