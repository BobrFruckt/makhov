import java.util.*;
import java.util.stream.Collectors;

public class MessageProcessor {

    // 3. Вернуть только неповторяющиеся сообщения в порядке первого вхождения
    public static List<Message> getUniqueOrdered(List<Message> messages) {
        Set<Message> seen = new LinkedHashSet<>(messages);
        return new ArrayList<>(seen);
    }

    // 4. Удалить все сообщения с заданным приоритетом
    public static void removeByPriority(List<Message> messages, Message.Priority priority) {
        System.out.println("До удаления (" + priority + "): " + messages.size());
        messages.removeIf(m -> m.getPriority() == priority);
        System.out.println("После удаления: " + messages.size());
    }

    // 5. Удалить все сообщения, кроме тех, у кого заданный приоритет
    public static void keepOnlyPriority(List<Message> messages, Message.Priority priority) {
        System.out.println("До удаления (оставить " + priority + "): " + messages.size());
        messages.removeIf(m -> m.getPriority() != priority);
        System.out.println("После удаления: " + messages.size());
    }

    // 6. Количество сообщений для каждого приоритета
    public static void countByPriority(List<Message> messages) {
        Map<Message.Priority, Long> map = messages.stream()
                .collect(Collectors.groupingBy(Message::getPriority, Collectors.counting()));
        System.out.println("Кол-во по приоритетам: " + map);
    }

    // 7. Количество сообщений для каждого кода
    public static void countByCode(List<Message> messages) {
        Map<Integer, Long> map = messages.stream()
                .collect(Collectors.groupingBy(Message::getCode, Collectors.counting()));
        System.out.println("Кол-во по кодам: " + map);
    }

    // 8. Количество уникальных сообщений
    public static void countUnique(List<Message> messages) {
        long uniqueCount = messages.stream().distinct().count();
        System.out.println("Уникальных сообщений: " + uniqueCount);
    }
}