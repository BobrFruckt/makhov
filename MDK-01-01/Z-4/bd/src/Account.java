public class Account {
    private int id;
    private String fullName;
    private String accountNumber;
    private double balance;
    private String type; // BASIC, PREMIUM, VIP
    private boolean bonusReceived;

    public Account(int id, String fullName, String accountNumber, double balance, String type, boolean bonusReceived) {
        this.id = id;
        this.fullName = fullName;
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.type = type;
        this.bonusReceived = bonusReceived;
    }

    // Геттеры и сеттеры
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }
    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public boolean isBonusReceived() { return bonusReceived; }
    public void setBonusReceived(boolean bonusReceived) { this.bonusReceived = bonusReceived; }

    @Override
    public String toString() {
        return String.format("%s (%s) - баланс: %.2f руб. (тип: %s, бонус: %s)",
                fullName, accountNumber, balance, type, bonusReceived ? "получен" : "не получен");
    }
}