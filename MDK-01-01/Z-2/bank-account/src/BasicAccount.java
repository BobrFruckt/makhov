public class BasicAccount extends Account {
    public BasicAccount(String fullName, String accountNumber, double initialBalance) {
        super(fullName, accountNumber, initialBalance);
    }

    @Override
    protected double calculateCashback(double paymentAmount) {
        if (paymentAmount >= 10000) {
            return paymentAmount * 0.01; // 1% кешбэк
        }
        return 0;
    }

    @Override
    public void deductMonthlyFee() {
        double fee = 100.0;
        if (balance < fee) {
            throw new IllegalArgumentException("Недостаточно средств для списания ежемесячной платы (100 руб.)");
        }
        balance -= fee;
        System.out.printf("Списана ежемесячная плата 100 руб. со счета %s (%s). Баланс: %.2f%n",
                getAccountNumber(), getFullName(), balance);
    }
}