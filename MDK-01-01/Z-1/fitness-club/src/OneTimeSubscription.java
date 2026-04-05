import java.time.LocalDate;
import java.time.LocalTime;

public class OneTimeSubscription extends Subscription {
    public OneTimeSubscription(Person owner, LocalDate registrationDate, LocalDate expirationDate) {
        super(owner, registrationDate, expirationDate);
    }

    @Override
    public boolean canAccessGym(LocalTime time) {
        return isValid() && time.isAfter(LocalTime.of(8, 0)) && time.isBefore(LocalTime.of(22, 0));
    }

    @Override
    public boolean canAccessPool(LocalTime time) {
        return isValid() && time.isAfter(LocalTime.of(8, 0)) && time.isBefore(LocalTime.of(22, 0));
    }

    @Override
    public boolean canAccessGroup(LocalTime time) {
        return false; // разовый абонемент не даёт доступа к групповым
    }
}