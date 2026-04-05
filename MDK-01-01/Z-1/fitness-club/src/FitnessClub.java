import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class FitnessClub {
    private List<Subscription> gymVisitors = new ArrayList<>();
    private List<Subscription> poolVisitors = new ArrayList<>();
    private List<Subscription> groupVisitors = new ArrayList<>();

    // регистрация в тренажерном зале
    public boolean registerGym(Subscription sub, LocalTime time) {
        if (sub.canAccessGym(time)) {
            gymVisitors.add(sub);
            System.out.println(sub.getOwner() + " зарегистрирован в тренажерном зале в " + time);
            return true;
        } else {
            System.out.println(sub.getOwner() + " НЕ может зайти в тренажерный зал в " + time);
            return false;
        }
    }

    // регистрация в бассейне
    public boolean registerPool(Subscription sub, LocalTime time) {
        if (sub.canAccessPool(time)) {
            poolVisitors.add(sub);
            System.out.println(sub.getOwner() + " зарегистрирован в бассейне в " + time);
            return true;
        } else {
            System.out.println(sub.getOwner() + " НЕ может зайти в бассейн в " + time);
            return false;
        }
    }

    // регистрация на групповое занятие
    public boolean registerGroup(Subscription sub, LocalTime time) {
        if (sub.canAccessGroup(time)) {
            groupVisitors.add(sub);
            System.out.println(sub.getOwner() + " зарегистрирован на групповом занятии в " + time);
            return true;
        } else {
            System.out.println(sub.getOwner() + " НЕ может посетить групповое занятие в " + time);
            return false;
        }
    }

    // закрытие клуба – все покидают залы
    public void close() {
        System.out.println("\n=== Фитнес-клуб закрывается ===");
        if (!gymVisitors.isEmpty()) {
            System.out.println("Клиенты покидают тренажерный зал: " + gymVisitors.size() + " человек");
            gymVisitors.clear();
        }
        if (!poolVisitors.isEmpty()) {
            System.out.println("Клиенты покидают бассейн: " + poolVisitors.size() + " человек");
            poolVisitors.clear();
        }
        if (!groupVisitors.isEmpty()) {
            System.out.println("Клиенты покидают групповые занятия: " + groupVisitors.size() + " человек");
            groupVisitors.clear();
        }
        System.out.println("Клуб закрыт.\n");
    }

    // показать текущее количество посетителей
    public void showVisitorsCount() {
        System.out.println("Текущие посетители: тренажерка=" + gymVisitors.size() +
                ", бассейн=" + poolVisitors.size() +
                ", групповые=" + groupVisitors.size());
    }
}