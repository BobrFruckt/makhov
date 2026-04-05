import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        List<Account> basicClients = new ArrayList<>();
        List<Account> premiumClients = new ArrayList<>();
        List<Account> vipClients = new ArrayList<>();

        Random random = new Random();

        // Базовые клиенты (ФИО)
        String[] basicNames = {
                "Иванов Иван Иванович",
                "Петров Петр Петрович",
                "Сидоров Алексей Владимирович",
                "Кузнецова Елена Дмитриевна",
                "Смирнов Денис Андреевич"
        };
        for (int i = 0; i < 5; i++) {
            String accNum = generateAccountNumber(random);
            BasicAccount acc = new BasicAccount(basicNames[i], accNum, 25000);
            basicClients.add(acc);
        }

        // Премиум клиенты
        String[] premiumNames = {
                "Михайлов Михаил Сергеевич",
                "Федорова Анна Игоревна",
                "Соколов Павел Николаевич",
                "Морозова Татьяна Владимировна",
                "Волков Артем Евгеньевич"
        };
        for (int i = 0; i < 5; i++) {
            String accNum = generateAccountNumber(random);
            PremiumAccount acc = new PremiumAccount(premiumNames[i], accNum, 50000);
            premiumClients.add(acc);
        }

        // VIP клиенты
        String[] vipNames = {
                "Королева Екатерина Алексеевна",
                "Романов Дмитрий Павлович",
                "Орлова Наталья Сергеевна",
                "Тихонов Владимир Константинович",
                "Васильева Ольга Игоревна"
        };
        for (int i = 0; i < 5; i++) {
            String accNum = generateAccountNumber(random);
            VipAccount acc = new VipAccount(vipNames[i], accNum, 300000);
            vipClients.add(acc);
        }

        List<Account> allClients = new ArrayList<>();
        allClients.addAll(basicClients);
        allClients.addAll(premiumClients);
        allClients.addAll(vipClients);

        System.out.println("=== Демонстрация работы банковских счетов ===\n");

        System.out.println("--- Текущие балансы ---");
        for (Account acc : allClients) {
            System.out.println(acc);
        }

        System.out.println("\n--- Оплата услуг ---");
        try {
            // Базовый клиент (Иванов Иван Иванович)
            basicClients.get(0).payService(5000);
            basicClients.get(0).payService(15000);
            // Премиум клиент (Михайлов Михаил Сергеевич)
            premiumClients.get(0).payService(20000);
            // VIP клиент (Королева Екатерина Алексеевна)
            vipClients.get(0).payService(5000);
            vipClients.get(0).payService(50000);
            vipClients.get(0).payService(200000);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка при оплате услуги: " + e.getMessage());
        }

        System.out.println("\n--- Переводы ---");
        try {
            // Переводим от второго базового (Петров П.П.) ко второму премиум (Федорова А.И.)
            Account from = basicClients.get(1);
            Account to = premiumClients.get(1);
            from.transfer(to, 2000);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка перевода: " + e.getMessage());
        }

        try {
            // Попытка перевода с недостатком средств (третий базовый -> третий VIP)
            basicClients.get(2).transfer(vipClients.get(2), 100000);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка перевода (недостаточно средств): " + e.getMessage());
        }

        System.out.println("\n--- Ежемесячная плата ---");
        for (Account acc : basicClients) {
            try {
                acc.deductMonthlyFee();
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка списания платы: " + e.getMessage());
            }
        }
        for (Account acc : premiumClients) {
            acc.deductMonthlyFee();
        }
        for (Account acc : vipClients) {
            acc.deductMonthlyFee();
        }

        System.out.println("\n--- Итоговые балансы ---");
        for (Account acc : allClients) {
            System.out.println(acc);
        }
    }

    private static String generateAccountNumber(Random random) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 20; i++) {
            sb.append(random.nextInt(10));
        }
        return sb.toString();
    }
}