#include <iostream>
#include <string>

using namespace std;

// ========== ЗАДАНИЕ 1: Класс Car ==========
class Car {
private:
    string name;
    int speed;

public:
    Car(const string& n = "", int s = 0) : name(n), speed(s) {}

    // Оператор == (равенство имени и скорости)
    bool operator==(const Car& other) const {
        return (name == other.name && speed == other.speed);
    }

    // Оператор < (сравнение по скорости)
    bool operator<(const Car& other) const {
        return speed < other.speed;
    }

    // Оператор > (сравнение по скорости)
    bool operator>(const Car& other) const {
        return speed > other.speed;
    }

    // Для вывода информации
    void print() const {
        cout << "Car: " << name << ", speed: " << speed << " km/h" << endl;
    }
};

// ========== ЗАДАНИЕ 2: Класс Account ==========
class Account {
private:
    string name;
    double balance;   // остаток
    double expense;   // расход (суммарный)
    double income;    // доход (суммарный)

public:
    Account(const string& n = "", double initialBalance = 0)
        : name(n), balance(initialBalance), expense(0), income(0) {
    }

    // Префиксный инкремент: увеличиваем доход на 1
    Account& operator++() {
        income++;
        balance++;
        return *this;
    }

    // Постфиксный инкремент (для полноты)
    Account operator++(int) {
        Account temp = *this;
        ++(*this);
        return temp;
    }

    // Префиксный декремент: увеличиваем расход на 1
    Account& operator--() {
        expense++;
        balance--;
        return *this;
    }

    // Постфиксный декремент
    Account operator--(int) {
        Account temp = *this;
        --(*this);
        return temp;
    }

    // Оператор сложения с числом (возвращает новый объект)
    // Если число > 0 -> прибавляем к доходу
    // Если число < 0 -> прибавляем |число| к расходу
    Account operator+(double num) const {
        Account result = *this;
        if (num > 0) {
            result.income += num;
            result.balance += num;
        }
        else if (num < 0) {
            double absNum = -num;
            result.expense += absNum;
            result.balance -= absNum;
        }
        return result;
    }

    // Оператор += (для удобства, изменяет текущий объект)
    Account& operator+=(double num) {
        *this = *this + num;  // используем уже определённый operator+
        return *this;
    }

    // Вывод информации
    void print() const {
        cout << "Account: " << name << endl;
        cout << "  Balance: " << balance << endl;
        cout << "  Total income: " << income << endl;
        cout << "  Total expense: " << expense << endl;
    }
};

// ========== ДЕМОНСТРАЦИЯ ==========
int main() {
    setlocale(LC_ALL, "Russian");

    cout << "===== ЗАДАНИЕ 1: Класс Car =====" << endl;
    Car car1("Toyota", 180);
    Car car2("BMW", 220);
    Car car3("Toyota", 180);

    car1.print();
    car2.print();
    car3.print();

    cout << "\nСравнения:" << endl;
    cout << "car1 == car3: " << (car1 == car3 ? "true" : "false") << endl;
    cout << "car1 == car2: " << (car1 == car2 ? "true" : "false") << endl;
    cout << "car1 < car2:  " << (car1 < car2 ? "true" : "false") << endl;
    cout << "car2 > car3:  " << (car2 > car3 ? "true" : "false") << endl;

    cout << "\n===== ЗАДАНИЕ 2: Класс Account =====" << endl;
    Account acc("Иван", 1000.0);
    acc.print();

    cout << "\n--- Инкремент (увеличение дохода) ---" << endl;
    ++acc;               // доход +1, баланс +1
    acc.print();

    cout << "\n--- Декремент (увеличение расхода) ---" << endl;
    --acc;               // расход +1, баланс -1
    acc.print();

    cout << "\n--- Оператор + (положительное число) ---" << endl;
    Account acc2 = acc + 500.0;   // доход +500, баланс +500
    cout << "Новый аккаунт (acc2 = acc + 500):" << endl;
    acc2.print();

    cout << "\n--- Оператор + (отрицательное число) ---" << endl;
    Account acc3 = acc + (-200.0); // расход +200, баланс -200
    cout << "Новый аккаунт (acc3 = acc + (-200)):" << endl;
    acc3.print();

    cout << "\n--- Оператор += (изменение текущего) ---" << endl;
    acc += 100.0;
    cout << "После acc += 100:" << endl;
    acc.print();

    return 0;
}