import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AccountDao {

    // === CREATE ===
    public void createAccount(Account account) {
        String sql = "INSERT INTO accounts (full_name, account_number, balance, type, bonus_received) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, account.getFullName());
            pstmt.setString(2, account.getAccountNumber());
            pstmt.setDouble(3, account.getBalance());
            pstmt.setString(4, account.getType());
            pstmt.setInt(5, account.isBonusReceived() ? 1 : 0);
            pstmt.executeUpdate();
            System.out.println("Счёт добавлен: " + account.getAccountNumber());
        } catch (SQLException e) {
            System.err.println("Ошибка добавления счёта: " + e.getMessage());
        }
    }

    // === READ (по id) ===
    public Account getAccountById(int id) {
        String sql = "SELECT * FROM accounts WHERE id = ?";
        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return extractAccount(rs);
            }
        } catch (SQLException e) {
            System.err.println("Ошибка получения счёта: " + e.getMessage());
        }
        return null;
    }

    // READ по номеру счета
    public Account getAccountByNumber(String accountNumber) {
        String sql = "SELECT * FROM accounts WHERE account_number = ?";
        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, accountNumber);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return extractAccount(rs);
            }
        } catch (SQLException e) {
            System.err.println("Ошибка получения счёта: " + e.getMessage());
        }
        return null;
    }

    // READ все счета
    public List<Account> getAllAccounts() {
        List<Account> list = new ArrayList<>();
        String sql = "SELECT * FROM accounts";
        try (Connection conn = DatabaseHelper.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(extractAccount(rs));
            }
        } catch (SQLException e) {
            System.err.println("Ошибка получения всех счетов: " + e.getMessage());
        }
        return list;
    }

    // === UPDATE ===
    public void updateAccount(Account account) {
        String sql = "UPDATE accounts SET full_name = ?, balance = ?, type = ?, bonus_received = ? WHERE account_number = ?";
        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, account.getFullName());
            pstmt.setDouble(2, account.getBalance());
            pstmt.setString(3, account.getType());
            pstmt.setInt(4, account.isBonusReceived() ? 1 : 0);
            pstmt.setString(5, account.getAccountNumber());
            int rows = pstmt.executeUpdate();
            if (rows > 0) System.out.println("Счёт обновлён: " + account.getAccountNumber());
            else System.out.println("Счёт не найден.");
        } catch (SQLException e) {
            System.err.println("Ошибка обновления счёта: " + e.getMessage());
        }
    }

    // === DELETE ===
    public void deleteAccount(String accountNumber) {
        String sql = "DELETE FROM accounts WHERE account_number = ?";
        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, accountNumber);
            int rows = pstmt.executeUpdate();
            if (rows > 0) System.out.println("Счёт удалён: " + accountNumber);
            else System.out.println("Счёт не найден.");
        } catch (SQLException e) {
            System.err.println("Ошибка удаления счёта: " + e.getMessage());
        }
    }

    // === ВЫБОРКИ ПО ПАРАМЕТРАМ ===
    public List<Account> getAccountsByType(String type) {
        List<Account> list = new ArrayList<>();
        String sql = "SELECT * FROM accounts WHERE type = ?";
        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, type);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                list.add(extractAccount(rs));
            }
        } catch (SQLException e) {
            System.err.println("Ошибка выборки по типу: " + e.getMessage());
        }
        return list;
    }

    public List<Account> getAccountsByBalanceRange(double min, double max) {
        List<Account> list = new ArrayList<>();
        String sql = "SELECT * FROM accounts WHERE balance BETWEEN ? AND ?";
        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setDouble(1, min);
            pstmt.setDouble(2, max);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                list.add(extractAccount(rs));
            }
        } catch (SQLException e) {
            System.err.println("Ошибка выборки по балансу: " + e.getMessage());
        }
        return list;
    }

    // === ПЕРЕВОД СРЕДСТВ С ТРАНЗАКЦИЕЙ ===
    public void transferMoney(String fromAccountNumber, String toAccountNumber, double amount) {
        Connection conn = null;
        try {
            conn = DatabaseHelper.getConnection();
            conn.setAutoCommit(false); // начинаем транзакцию

            // Проверяем, что счета существуют и сумма положительна
            if (amount <= 0) throw new IllegalArgumentException("Сумма перевода должна быть > 0");

            Account from = getAccountByNumber(fromAccountNumber);
            Account to = getAccountByNumber(toAccountNumber);
            if (from == null) throw new IllegalArgumentException("Счёт отправителя не найден");
            if (to == null) throw new IllegalArgumentException("Счёт получателя не найден");
            if (from.getBalance() < amount) throw new IllegalArgumentException("Недостаточно средств");

            // Списываем
            String sqlUpdate = "UPDATE accounts SET balance = balance - ? WHERE account_number = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(sqlUpdate)) {
                pstmt.setDouble(1, amount);
                pstmt.setString(2, fromAccountNumber);
                pstmt.executeUpdate();
            }

            // Зачисляем
            sqlUpdate = "UPDATE accounts SET balance = balance + ? WHERE account_number = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(sqlUpdate)) {
                pstmt.setDouble(1, amount);
                pstmt.setString(2, toAccountNumber);
                pstmt.executeUpdate();
            }

            conn.commit(); // фиксируем транзакцию
            System.out.printf("Перевод %.2f руб. со счёта %s на счёт %s выполнен успешно.\n",
                    amount, fromAccountNumber, toAccountNumber);

        } catch (Exception e) {
            if (conn != null) {
                try {
                    conn.rollback(); // откат при ошибке
                    System.out.println("Транзакция откачена. Ошибка: " + e.getMessage());
                } catch (SQLException ex) {
                    System.err.println("Ошибка отката: " + ex.getMessage());
                }
            }
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    System.err.println("Ошибка закрытия соединения: " + e.getMessage());
                }
            }
        }
    }

    // Вспомогательный метод для извлечения Account из ResultSet
    private Account extractAccount(ResultSet rs) throws SQLException {
        return new Account(
                rs.getInt("id"),
                rs.getString("full_name"),
                rs.getString("account_number"),
                rs.getDouble("balance"),
                rs.getString("type"),
                rs.getInt("bonus_received") == 1
        );
    }
}