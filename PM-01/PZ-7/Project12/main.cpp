#include <iostream>
#include <string>

using namespace std;

// ================= ЗАДАНИЕ 1 И 2 =================
class Account {
private:
    string name;          // Название счета
    double balance;       // Текущий остаток (сальдо)
    double totalExpense;  // Суммарный расход
    double totalIncome;   // Суммарный доход

    static double totalCash; // Всего денег в кассе (статическое поле)

public:
    // Конструктор: принимает начальное сальдо и (опционально) название счета
    Account(double initialBalance, const string& accName = "Unknown")
        : name(accName), balance(initialBalance), totalExpense(0), totalIncome(0) {
        totalCash += initialBalance;
        cout << "Создан счет \"" << name << "\" с начальным балансом " << balance << endl;
    }

    // Деструктор: при удалении счета вычитаем его баланс из общей кассы
    ~Account() {
        totalCash -= balance;
        cout << "Счет \"" << name << "\" закрыт. Остаток " << balance << " изъят из кассы." << endl;
    }

    // Функция расхода
    void expense(double amount) {
        if (amount <= 0) {
            cout << "Ошибка: сумма расхода должна быть положительной!" << endl;
            return;
        }
        if (amount > balance) {
            cout << "Ошибка: недостаточно средств! Текущий баланс: " << balance << endl;
            return;
        }
        totalExpense += amount;
        balance -= amount;
        totalCash -= amount;
        cout << "Расход " << amount << " по счету \"" << name << "\". Новый баланс: " << balance << endl;
    }

    // Функция дохода
    void income(double amount) {
        if (amount <= 0) {
            cout << "Ошибка: сумма дохода должна быть положительной!" << endl;
            return;
        }
        totalIncome += amount;
        balance += amount;
        totalCash += amount;
        cout << "Доход " << amount << " по счету \"" << name << "\". Новый баланс: " << balance << endl;
    }

    // Вывод информации о счете
    void print() const {
        cout << "\n=== Счет \"" << name << "\" ===" << endl;
        cout << "Текущий остаток: " << balance << endl;
        cout << "Суммарный доход: " << totalIncome << endl;
        cout << "Суммарный расход: " << totalExpense << endl;
    }

    // Статическая функция для получения приветствия (Задание 2)
    static string greeting() {
        return "Вас приветствует Наш Банк!";
    }

    // Статическая функция для получения общей кассы
    static double getTotalCash() {
        return totalCash;
    }
};

// Инициализация статического поля
double Account::totalCash = 0.0;

// ================= ЗАДАНИЕ 3 =================
class Bank {
protected:
    double bankPercent; // процент банка (например, 0.05 = 5%)
public:
    Bank(double percent) : bankPercent(percent) {}

    virtual void GetPercent(double sum) const {
        double percentValue = sum * bankPercent;
        cout << "Ваш процент по банку составляет: " << percentValue << " (bankPercent = " << bankPercent << " от " << sum << ")" << endl;
    }

    virtual ~Bank() {}
};

class MicroBank : public Bank {
private:
    double microPercent;
public:
    MicroBank(double microP, double bankP) : Bank(bankP), microPercent(microP) {}

    void GetPercent(double sum) const override {
        double totalPercent = microPercent + bankPercent;
        double percentValue = sum * totalPercent;
        cout << "Ваш процент по микробанку составляет: " << percentValue
            << " (microPercent + bankPercent = " << microPercent << " + " << bankPercent
            << " = " << totalPercent << " от " << sum << ")" << endl;
    }
};

// ================= ДЕМОНСТРАЦИЯ В MAIN =================
int main() {
    setlocale(LC_ALL, "Russian");

    // Задание 2: статическая функция
    cout << Account::greeting() << endl << endl;

    // Задание 1: создание счетов
    Account acc1(1000, "Иван");
    Account acc2(500, "Мария");

    cout << "\nОбщая касса после создания счетов: " << Account::getTotalCash() << endl;

    // Операции по счетам
    acc1.income(200);
    acc2.expense(100);
    acc1.expense(50);
    acc2.income(300);

    cout << "\nОбщая касса после операций: " << Account::getTotalCash() << endl;

    // Вывод информации о счетах
    acc1.print();
    acc2.print();

    // Задание 3: демонстрация виртуальной функции
    cout << "\n=== Задание 3: Виртуальные функции ===" << endl;
    Bank* bank1 = new Bank(0.05);        // 5%
    Bank* bank2 = new MicroBank(0.03, 0.05); // microPercent=3%, bankPercent=5%

    bank1->GetPercent(1000);
    bank2->GetPercent(1000);

    delete bank1;
    delete bank2;

    return 0;
}