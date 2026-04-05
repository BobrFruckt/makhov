import java.time.LocalDate;
import java.time.LocalTime;

public class Main {
    public static void main(String[] args) {
        // создаём владельцев
        Person ivan = new Person("Иван", "Петров", 1990);
        Person maria = new Person("Мария", "Иванова", 1985);
        Person oleg = new Person("Олег", "Сидоров", 2000);

        // создаём абонементы (дата регистрации – сегодня, дата окончания – через 30 дней)
        LocalDate today = LocalDate.now();
        LocalDate nextMonth = today.plusDays(30);

        Subscription oneTime = new OneTimeSubscription(ivan, today, nextMonth);
        Subscription daySub = new DaySubscription(maria, today, nextMonth);
        Subscription fullSub = new FullSubscription(oleg, today, nextMonth);

        // создаём клуб
        FitnessClub club = new FitnessClub();

        // время посещения
        LocalTime morning = LocalTime.of(10, 0);   // 10:00
        LocalTime afternoon = LocalTime.of(14, 0); // 14:00
        LocalTime evening = LocalTime.of(20, 0);   // 20:00

        System.out.println("=== Регистрация посещений ===");
        club.registerGym(oneTime, morning);   // разовый – может
        club.registerGym(daySub, afternoon);  // дневной – может (до 16)
        club.registerGym(daySub, evening);    // дневной – не может (после 16)
        club.registerPool(fullSub, evening);  // полный – может
        club.registerPool(daySub, morning);   // дневной – не может (бассейн запрещён)
        club.registerGroup(daySub, morning);  // дневной – может (групповые до 16)
        club.registerGroup(fullSub, evening); // полный – может
        club.registerGroup(oneTime, morning); // разовый – не может

        club.showVisitorsCount();

        // закрытие клуба
        club.close();

        // попытка посещения после закрытия (все списки пусты)
        System.out.println("=== Попытка посещения после закрытия ===");
        club.registerGym(fullSub, LocalTime.of(21, 0));
    }
}