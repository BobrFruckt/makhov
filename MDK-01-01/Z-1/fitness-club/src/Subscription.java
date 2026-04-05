import java.time.LocalDate;
import java.time.LocalTime;

public abstract class Subscription {
    protected Person owner;
    protected LocalDate registrationDate;
    protected LocalDate expirationDate;

    public Subscription(Person owner, LocalDate registrationDate, LocalDate expirationDate) {
        this.owner = owner;
        this.registrationDate = registrationDate;
        this.expirationDate = expirationDate;
    }

    public Person getOwner() { return owner; }
    public LocalDate getExpirationDate() { return expirationDate; }

    public boolean isValid() {
        LocalDate today = LocalDate.now();
        return !today.isBefore(registrationDate) && !today.isAfter(expirationDate);
    }

    // проверка доступа к тренажерному залу
    public abstract boolean canAccessGym(LocalTime time);

    // проверка доступа к бассейну
    public abstract boolean canAccessPool(LocalTime time);

    // проверка доступа к групповым занятиям
    public abstract boolean canAccessGroup(LocalTime time);
}