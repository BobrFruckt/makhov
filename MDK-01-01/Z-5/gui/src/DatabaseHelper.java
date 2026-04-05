import java.sql.*;

public class DatabaseHelper {
    private static final String DB_URL = "jdbc:sqlite:fitness.db";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }

    public static void createTables() {
        String usersTable = "CREATE TABLE IF NOT EXISTS users (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "login TEXT UNIQUE NOT NULL," +
                "password TEXT NOT NULL," +
                "role TEXT NOT NULL CHECK(role IN ('ADMIN', 'TRAINER', 'CLIENT'))" +
                ")";
        String clientsTable = "CREATE TABLE IF NOT EXISTS clients (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "user_id INTEGER UNIQUE NOT NULL," +
                "name TEXT NOT NULL," +
                "age INTEGER," +
                "gender TEXT," +
                "phone TEXT," +
                "FOREIGN KEY(user_id) REFERENCES users(id) ON DELETE CASCADE" +
                ")";
        String workoutsTable = "CREATE TABLE IF NOT EXISTS workouts (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "client_id INTEGER NOT NULL," +
                "trainer_id INTEGER NOT NULL," +
                "date_time TEXT NOT NULL," +
                "duration INTEGER," +
                "FOREIGN KEY(client_id) REFERENCES clients(id)," +
                "FOREIGN KEY(trainer_id) REFERENCES users(id)" +
                ")";
        String exercisePlansTable = "CREATE TABLE IF NOT EXISTS exercise_plans (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "client_id INTEGER NOT NULL," +
                "exercise_name TEXT NOT NULL," +
                "sets INTEGER," +
                "repetitions INTEGER," +
                "progress TEXT," +
                "FOREIGN KEY(client_id) REFERENCES clients(id)" +
                ")";
        String attendanceTable = "CREATE TABLE IF NOT EXISTS attendance (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "client_id INTEGER NOT NULL," +
                "date TEXT NOT NULL," +
                "status TEXT CHECK(status IN ('PRESENT', 'ABSENT'))," +
                "FOREIGN KEY(client_id) REFERENCES clients(id)" +
                ")";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(usersTable);
            stmt.execute(clientsTable);
            stmt.execute(workoutsTable);
            stmt.execute(exercisePlansTable);
            stmt.execute(attendanceTable);
            System.out.println("Таблицы созданы/существуют.");
        } catch (SQLException e) {
            System.err.println("Ошибка создания таблиц: " + e.getMessage());
        }
    }

    // Предзаполнение тестовыми пользователями
    public static void insertTestData() {
        try (Connection conn = getConnection()) {
            // Проверяем, есть ли уже пользователи
            PreparedStatement ps = conn.prepareStatement("SELECT COUNT(*) FROM users");
            ResultSet rs = ps.executeQuery();
            if (rs.next() && rs.getInt(1) > 0) return;

            // Админ
            String sql = "INSERT INTO users (login, password, role) VALUES (?, ?, ?)";
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setString(1, "admin");
                pstmt.setString(2, "admin");
                pstmt.setString(3, "ADMIN");
                pstmt.executeUpdate();
            }
            // Тренер
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setString(1, "trainer");
                pstmt.setString(2, "trainer");
                pstmt.setString(3, "TRAINER");
                pstmt.executeUpdate();
            }
            // Клиент (связанный с записью в clients)
            try (PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                pstmt.setString(1, "client1");
                pstmt.setString(2, "client1");
                pstmt.setString(3, "CLIENT");
                pstmt.executeUpdate();
                ResultSet generated = pstmt.getGeneratedKeys();
                if (generated.next()) {
                    int userId = generated.getInt(1);
                    String clientSql = "INSERT INTO clients (user_id, name, age, gender, phone) VALUES (?, ?, ?, ?, ?)";
                    try (PreparedStatement cp = conn.prepareStatement(clientSql)) {
                        cp.setInt(1, userId);
                        cp.setString(2, "Иван Петров");
                        cp.setInt(3, 30);
                        cp.setString(4, "М");
                        cp.setString(5, "+7 123 456-78-90");
                        cp.executeUpdate();
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println("Ошибка вставки тестовых данных: " + e.getMessage());
        }
    }
}