public class PremiumAccount extends Account {
    public PremiumAccount(String fullName, String accountNumber, double initialBalance) {
        super(fullName, accountNumber, initialBalance);
    }

    @Override
    protected double calculateCashback(double paymentAmount) {
        if (paymentAmount >= 10000) {
            return paymentAmount * 0.05; // 5% кешбэк
        }
        return 0;
    }

    @Override
    public void deductMonthlyFee() {
        // Премиум – бесплатное обслуживание
        System.out.printf("Ежемесячная плата не взимается для премиум-счета %s (%s).%n",
                getAccountNumber(), getFullName());
    }
}