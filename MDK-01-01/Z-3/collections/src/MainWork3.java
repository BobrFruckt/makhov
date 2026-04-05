import java.util.*;

public class MainWork3 {
    private static final Map<String, String> nameToPhone = new HashMap<>();
    private static final Map<String, String> phoneToName = new HashMap<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Телефонная книга. Команды:");
        System.out.println("  <имя>               - показать контакт");
        System.out.println("  <номер телефона>    - показать контакт");
        System.out.println("  LIST                - показать всех абонентов по алфавиту");
        System.out.println("  exit                - выход");

        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("exit")) break;

            if (input.equalsIgnoreCase("LIST")) {
                printAllSorted();
                continue;
            }

            // Если ввод похож на номер телефона (цифры, +, -, пробелы — упрощённо)
            if (isPhoneNumber(input)) {
                handlePhoneInput(input);
            } else {
                handleNameInput(input);
            }
        }
        scanner.close();
    }

    private static boolean isPhoneNumber(String s) {
        // Простейшая проверка: содержит хотя бы одну цифру и не слишком длинный
        return s.matches(".*\\d.*") && !s.matches(".*[a-zA-Zа-яА-Я].*");
    }

    private static void handleNameInput(String name) {
        if (nameToPhone.containsKey(name)) {
            String phone = nameToPhone.get(name);
            System.out.println("Контакт: " + name + " -> " + phone);
        } else {
            System.out.print("Введите номер телефона для " + name + ": ");
            String phone = scanner.nextLine().trim();
            if (phone.isEmpty()) {
                System.out.println("Номер не может быть пустым.");
                return;
            }
            // Проверяем, не занят ли номер другим именем
            if (phoneToName.containsKey(phone)) {
                String existingName = phoneToName.get(phone);
                System.out.println("Ошибка: номер " + phone + " уже принадлежит " + existingName);
                return;
            }
            nameToPhone.put(name, phone);
            phoneToName.put(phone, name);
            System.out.println("Добавлен контакт: " + name + " (" + phone + ")");
        }
    }

    private static void handlePhoneInput(String phone) {
        if (phoneToName.containsKey(phone)) {
            String name = phoneToName.get(phone);
            System.out.println("Контакт: " + phone + " -> " + name);
        } else {
            System.out.print("Введите имя для номера " + phone + ": ");
            String name = scanner.nextLine().trim();
            if (name.isEmpty()) {
                System.out.println("Имя не может быть пустым.");
                return;
            }
            if (nameToPhone.containsKey(name)) {
                System.out.println("Ошибка: имя " + name + " уже существует с номером " + nameToPhone.get(name));
                return;
            }
            nameToPhone.put(name, phone);
            phoneToName.put(phone, name);
            System.out.println("Добавлен контакт: " + name + " (" + phone + ")");
        }
    }

    private static void printAllSorted() {
        if (nameToPhone.isEmpty()) {
            System.out.println("Телефонная книга пуста.");
            return;
        }
        List<String> sortedNames = new ArrayList<>(nameToPhone.keySet());
        Collections.sort(sortedNames);
        System.out.println("Список абонентов (по алфавиту):");
        for (String name : sortedNames) {
            System.out.println(name + " : " + nameToPhone.get(name));
        }
    }
}