public class VipAccount extends Account {
    public VipAccount(String fullName, String accountNumber, double initialBalance) {
        super(fullName, accountNumber, initialBalance);
    }

    @Override
    protected double calculateCashback(double paymentAmount) {
        if (paymentAmount >= 100000) {
            return paymentAmount * 0.10; // 10% кешбэк
        } else if (paymentAmount >= 10000) {
            return paymentAmount * 0.05; // 5% кешбэк
        } else {
            return paymentAmount * 0.01; // 1% кешбэк
        }
    }

    @Override
    public void deductMonthlyFee() {
        // VIP – бесплатное обслуживание
        System.out.printf("Ежемесячная плата не взимается для VIP-счета %s (%s).%n",
                getAccountNumber(), getFullName());
    }
}