public abstract class Account {
    protected String fullName;
    protected String accountNumber;
    protected double balance;
    protected boolean bonusReceived; // флаг получения приветственного бонуса

    public Account(String fullName, String accountNumber, double initialBalance) {
        if (fullName == null || fullName.trim().isEmpty())
            throw new IllegalArgumentException("ФИО не может быть пустым");
        if (!accountNumber.matches("\\d{20}"))
            throw new IllegalArgumentException("Номер счета должен содержать ровно 20 цифр");
        if (initialBalance < 0)
            throw new IllegalArgumentException("Начальный баланс не может быть отрицательным");
        this.fullName = fullName;
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
        this.bonusReceived = false;
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getFullName() {
        return fullName;
    }

    // Перевод средств на другой счет
    public void transfer(Account recipient, double amount) {
        if (recipient == null)
            throw new IllegalArgumentException("Счет получателя не существует");
        if (amount <= 0)
            throw new IllegalArgumentException("Сумма перевода должна быть положительной");
        if (balance - amount < 0)
            throw new IllegalArgumentException("Недостаточно средств на счете");
        this.balance -= amount;
        recipient.balance += amount;
        System.out.printf("Перевод %.2f руб. со счета %s (%s) на счет %s (%s) выполнен.%n",
                amount, this.accountNumber, this.fullName, recipient.accountNumber, recipient.fullName);
    }

    // Оплата услуги с начислением кешбэка и приветственного бонуса
    public void payService(double amount) {
        if (amount <= 0)
            throw new IllegalArgumentException("Сумма оплаты должна быть положительной");
        if (balance - amount < 0)
            throw new IllegalArgumentException("Недостаточно средств для оплаты услуги");

        // Списываем сумму услуги
        this.balance -= amount;
        System.out.printf("Оплачена услуга на сумму %.2f руб. со счета %s (%s).%n",
                amount, this.accountNumber, this.fullName);

        // Начисляем кешбэк (реализуется в наследниках)
        double cashback = calculateCashback(amount);
        if (cashback > 0) {
            this.balance += cashback;
            System.out.printf("Начислен кешбэк: %.2f руб.%n", cashback);
        }

        // Приветственный бонус за первую оплату услуги
        if (!bonusReceived) {
            this.balance += 1000;
            bonusReceived = true;
            System.out.println("Начислен приветственный бонус: 1000 руб.");
        }
    }

    // Абстрактный метод для расчёта кешбэка (реализуется в наследниках)
    protected abstract double calculateCashback(double paymentAmount);

    // Ежемесячная плата за обслуживание (реализуется в наследниках)
    public abstract void deductMonthlyFee();

    @Override
    public String toString() {
        return String.format("%s (счет %s): %.2f руб.", fullName, accountNumber, balance);
    }
}