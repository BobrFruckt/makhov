import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MessageGenerator {
    private static final Random random = new Random();
    private static final String[] WORDS = {"hello", "world", "java", "code", "bug", "fix", "test", "deploy"};

    public static List<Message> generateRandomMessages(int count) {
        List<Message> list = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            int code = random.nextInt(10) + 1;          // код от 1 до 10
            String text = WORDS[random.nextInt(WORDS.length)] + " " + random.nextInt(100);
            Message.Priority priority = Message.Priority.values()[random.nextInt(Message.Priority.values().length)];
            list.add(new Message(code, text, priority));
        }
        return list;
    }
}