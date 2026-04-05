import java.util.List;

public class MainBankDB {
    public static void main(String[] args) {
        // Создаём таблицы
        DatabaseHelper.createTables();

        AccountDao dao = new AccountDao();

        // === CREATE (добавляем несколько счетов) ===
        Account acc1 = new Account(0, "Иванов Иван Иванович", "11111111111111111111", 25000, "BASIC", false);
        Account acc2 = new Account(0, "Петров Петр Петрович", "22222222222222222222", 50000, "PREMIUM", false);
        Account acc3 = new Account(0, "Сидорова Анна Сергеевна", "33333333333333333333", 300000, "VIP", false);
        dao.createAccount(acc1);
        dao.createAccount(acc2);
        dao.createAccount(acc3);

        // === READ всех счетов ===
        System.out.println("\n=== Все счета ===");
        dao.getAllAccounts().forEach(System.out::println);

        // === READ по номеру счёта ===
        System.out.println("\n=== Поиск по номеру 22222222222222222222 ===");
        System.out.println(dao.getAccountByNumber("22222222222222222222"));

        // === UPDATE (изменим баланс и тип) ===
        Account accToUpdate = dao.getAccountByNumber("11111111111111111111");
        if (accToUpdate != null) {
            accToUpdate.setBalance(30000);
            accToUpdate.setType("PREMIUM");
            dao.updateAccount(accToUpdate);
        }

        // === ВЫБОРКА по типу ===
        System.out.println("\n=== Счета типа PREMIUM ===");
        dao.getAccountsByType("PREMIUM").forEach(System.out::println);

        // === ВЫБОРКА по диапазону баланса (20000 - 100000) ===
        System.out.println("\n=== Счета с балансом от 20000 до 100000 ===");
        dao.getAccountsByBalanceRange(20000, 100000).forEach(System.out::println);

        // === ПЕРЕВОД с транзакцией ===
        System.out.println("\n=== Перевод 5000 руб. от 111...111 к 222...222 ===");
        dao.transferMoney("11111111111111111111", "22222222222222222222", 5000);

        // Проверяем новые балансы
        System.out.println("\n=== Балансы после перевода ===");
        System.out.println(dao.getAccountByNumber("11111111111111111111"));
        System.out.println(dao.getAccountByNumber("22222222222222222222"));

        // === DELETE (удалим счёт 33333...) ===
        System.out.println("\n=== Удаление счёта 33333333333333333333 ===");
        dao.deleteAccount("33333333333333333333");

        // Итоговый список
        System.out.println("\n=== Оставшиеся счета ===");
        dao.getAllAccounts().forEach(System.out::println);
    }
}