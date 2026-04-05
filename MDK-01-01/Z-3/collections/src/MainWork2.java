import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
import java.util.regex.Pattern;

public class MainWork2 {
    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$"
    );
    private static final Set<String> emails = new HashSet<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Email manager. Commands: add <email> , list , exit");
        while (true) {
            System.out.print("> ");
            String line = scanner.nextLine().trim();
            if (line.equalsIgnoreCase("exit")) {
                break;
            }
            if (line.equalsIgnoreCase("list")) {
                if (emails.isEmpty()) {
                    System.out.println("Список пуст.");
                } else {
                    System.out.println("Сохранённые email:");
                    emails.forEach(System.out::println);
                }
                continue;
            }
            if (line.startsWith("add ")) {
                String email = line.substring(4).trim();
                if (isValidEmail(email)) {
                    if (emails.add(email)) {
                        System.out.println("Email добавлен: " + email);
                    } else {
                        System.out.println("Такой email уже есть.");
                    }
                } else {
                    System.out.println("Ошибка: неверный формат email.");
                }
                continue;
            }
            System.out.println("Неизвестная команда. Используйте: add <email>, list, exit");
        }
        scanner.close();
    }

    private static boolean isValidEmail(String email) {
        return EMAIL_PATTERN.matcher(email).matches();
    }
}