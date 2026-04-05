import java.util.ArrayList;
import java.util.List;

public class MainWork1 {
    public static void main(String[] args) {
        // 2. Создаём 20 случайных сообщений
        List<Message> original = MessageGenerator.generateRandomMessages(20);
        System.out.println("=== Исходный список (20 сообщений) ===");
        original.forEach(System.out::println);

        // 3. Неповторяющиеся в порядке добавления
        List<Message> uniqueOrdered = MessageProcessor.getUniqueOrdered(original);
        System.out.println("\n=== Уникальные в порядке добавления ===");
        uniqueOrdered.forEach(System.out::println);

        // 4. Удалить сообщения с заданным приоритетом (например, LOW)
        List<Message> list4 = new ArrayList<>(original);
        System.out.println("\n=== Удаление сообщений с приоритетом LOW ===");
        MessageProcessor.removeByPriority(list4, Message.Priority.LOW);
        list4.forEach(System.out::println);

        // 5. Оставить только заданный приоритет (например, HIGH)
        List<Message> list5 = new ArrayList<>(original);
        System.out.println("\n=== Оставить только приоритет HIGH ===");
        MessageProcessor.keepOnlyPriority(list5, Message.Priority.HIGH);
        list5.forEach(System.out::println);

        // 6. Подсчёт по приоритетам
        System.out.println("\n=== Подсчёт по приоритетам ===");
        MessageProcessor.countByPriority(original);

        // 7. Подсчёт по кодам
        System.out.println("\n=== Подсчёт по кодам ===");
        MessageProcessor.countByCode(original);

        // 8. Количество уникальных сообщений
        System.out.println("\n=== Подсчёт уникальных сообщений ===");
        MessageProcessor.countUnique(original);
    }
}