#include <iostream>
#include <string>
#include <limits>

using namespace std;

// ========================= ЗАДАНИЕ 1 =========================
class GoodsBatch {
protected:
    int quantity;           // количество товара в партии (штук)
    string name;            // наименование товара
    int day, month, year;   // дата поставки
    int sold;               // количество проданного товара
    int writtenOff;         // количество списанного товара

public:
    // Конструктор – инициализация новой партии
    GoodsBatch(int qty, const string& n, int d, int m, int y)
        : quantity(qty), name(n), day(d), month(m), year(y), sold(0), writtenOff(0) {
        cout << "Вызван конструктор GoodsBatch: количество=" << quantity
            << ", наименование=" << name << ", дата=" << day << "." << month << "." << year << endl;
    }

    // Продажа товара (по умолчанию 1 шт.)
    virtual void sell(int qty = 1) {
        cout << "Вызван GoodsBatch::sell(" << qty << ")" << endl;
        if (qty <= 0) {
            cout << "Ошибка: количество для продажи должно быть положительным!" << endl;
            return;
        }
        if (qty > quantity) {
            cout << "Ошибка: недостаточно товара! Остаток: " << quantity << endl;
            return;
        }
        quantity -= qty;
        sold += qty;
        cout << "Продано " << qty << " шт. Остаток: " << quantity << endl;
    }

    // Списание товара (по умолчанию 1 шт.)
    virtual void writeOff(int qty = 1) {
        cout << "Вызван GoodsBatch::writeOff(" << qty << ")" << endl;
        if (qty <= 0) {
            cout << "Ошибка: количество для списания должно быть положительным!" << endl;
            return;
        }
        if (qty > quantity) {
            cout << "Ошибка: нельзя списать больше, чем есть! Остаток: " << quantity << endl;
            return;
        }
        quantity -= qty;
        writtenOff += qty;
        cout << "Списано " << qty << " шт. Остаток: " << quantity << endl;
    }

    // Вывод остатка и наименования
    virtual void printRemaining() const {
        cout << "Вызван GoodsBatch::printRemaining()" << endl;
        cout << "Товар: " << name << ", остаток: " << quantity << " шт." << endl;
    }

    // Полный отчёт по партии
    virtual void printFullReport() const {
        cout << "Вызван GoodsBatch::printFullReport()" << endl;
        cout << "===== ПОЛНЫЙ ОТЧЁТ =====" << endl;
        cout << "Наименование: " << name << endl;
        cout << "Начальное количество: " << (quantity + sold + writtenOff) << " шт." << endl;
        cout << "Дата поставки: " << day << "." << month << "." << year << endl;
        cout << "Продано: " << sold << " шт." << endl;
        cout << "Списано: " << writtenOff << " шт." << endl;
        cout << "Текущий остаток: " << quantity << " шт." << endl;
        cout << "=======================" << endl;
    }

    virtual ~GoodsBatch() {}
};

// ========================= ЗАДАНИЕ 2 (ВАРИАНТ 2) =========================
class ExpiringGoodsBatch : public GoodsBatch {
protected:
    int remainingShelfLife;   // оставшийся срок годности (дней)

public:
    // Конструктор: добавляем срок годности в днях
    ExpiringGoodsBatch(int qty, const string& n, int d, int m, int y, int shelfLife)
        : GoodsBatch(qty, n, d, m, y), remainingShelfLife(shelfLife) {
        cout << "Вызван конструктор ExpiringGoodsBatch: срок годности=" << shelfLife << " дн." << endl;
    }

    // Новый день – уменьшаем срок годности
    void newDay() {
        cout << "Вызван ExpiringGoodsBatch::newDay()" << endl;
        if (remainingShelfLife > 0) {
            remainingShelfLife--;
            cout << "Срок годности уменьшен. Осталось дней: " << remainingShelfLife << endl;
        }
        else {
            cout << "Срок годности уже истёк!" << endl;
        }
    }

    // Переопределяем продажу с проверкой срока годности
    void sell(int qty = 1) override {
        cout << "Вызван ExpiringGoodsBatch::sell(" << qty << ")" << endl;
        if (remainingShelfLife <= 0) {
            cout << "Ошибка: срок годности истёк! Продажа невозможна." << endl;
            return;
        }
        GoodsBatch::sell(qty);
    }

    // Вывод остатка с указанием оставшегося срока годности
    void printRemaining() const override {
        cout << "Вызван ExpiringGoodsBatch::printRemaining()" << endl;
        cout << "Товар: " << name << ", остаток: " << quantity << " шт.";
        if (remainingShelfLife > 0)
            cout << ", срок годности: " << remainingShelfLife << " дн.";
        else
            cout << ", срок годности ИСТЁК!";
        cout << endl;
    }

    // Полный отчёт с учётом срока годности
    void printFullReport() const override {
        cout << "Вызван ExpiringGoodsBatch::printFullReport()" << endl;
        GoodsBatch::printFullReport();
        cout << "Оставшийся срок годности: " << (remainingShelfLife > 0 ? to_string(remainingShelfLife) + " дн." : "ИСТЁК") << endl;
    }
};

// ========================= ЗАДАНИЕ 3 (ОБРАБОТКА ОШИБОК) =========================
class ValidatedExpiringGoodsBatch : public ExpiringGoodsBatch {
public:
    ValidatedExpiringGoodsBatch(int qty, const string& n, int d, int m, int y, int shelfLife)
        : ExpiringGoodsBatch(qty, n, d, m, y, shelfLife) {
        // Проверка на отрицательное начальное количество
        if (qty < 0) {
            cout << "ОШИБКА: начальное количество не может быть отрицательным! Установлено 0." << endl;
            this->quantity = 0;
        }
        if (shelfLife < 0) {
            cout << "ОШИБКА: срок годности не может быть отрицательным! Установлено 0." << endl;
            this->remainingShelfLife = 0;
        }
    }

    void sell(int qty = 1) override {
        cout << "Вызван ValidatedExpiringGoodsBatch::sell(" << qty << ")" << endl;
        if (qty <= 0) {
            cout << "ОШИБКА: количество для продажи должно быть положительным!" << endl;
            return;
        }
        if (remainingShelfLife <= 0) {
            cout << "ОШИБКА: срок годности истёк – продажа невозможна!" << endl;
            return;
        }
        if (qty > quantity) {
            cout << "ОШИБКА: недостаточно товара! Запрошено " << qty << ", в наличии " << quantity << endl;
            return;
        }
        // Все проверки пройдены
        quantity -= qty;
        sold += qty;
        cout << "Продано " << qty << " шт. Остаток: " << quantity << endl;
    }

    void writeOff(int qty = 1) override {
        cout << "Вызван ValidatedExpiringGoodsBatch::writeOff(" << qty << ")" << endl;
        if (qty <= 0) {
            cout << "ОШИБКА: количество для списания должно быть положительным!" << endl;
            return;
        }
        if (qty > quantity) {
            cout << "ОШИБКА: нельзя списать больше, чем есть! Запрошено " << qty << ", в наличии " << quantity << endl;
            return;
        }
        quantity -= qty;
        writtenOff += qty;
        cout << "Списано " << qty << " шт. Остаток: " << quantity << endl;
    }
};

// =============== ТЕСТОВЫЕ СЦЕНАРИИ ДЛЯ ЗАДАНИЯ 1 ===============
void runTest1(GoodsBatch& batch, int testNum) {
    cout << "\n--- ЗАПУСК ТЕСТА " << testNum << " (ЗАДАНИЕ 1) ---" << endl;
    switch (testNum) {
    case 1:
        // Исходно: 100 шт., продажа 10, списание 5, продажа 20 -> остаток 65
        batch.sell(10);
        batch.writeOff(5);
        batch.sell(20);
        break;
    case 2:
        // Исходно: 50 шт., продажа 30, списание 2, продажа 1 -> остаток 17
        batch.sell(30);
        batch.writeOff(2);
        batch.sell(1);
        break;
    case 3:
        // Исходно: 200 шт., продажа 150, списание 30 -> остаток 20
        batch.sell(150);
        batch.writeOff(30);
        break;
    default:
        cout << "Неверный номер теста!" << endl;
        return;
    }
    batch.printRemaining();
    batch.printFullReport();
}

// =============== ТЕСТОВЫЕ СЦЕНАРИИ ДЛЯ ЗАДАНИЯ 2 ===============
void runTest2(ExpiringGoodsBatch& batch, int testNum) {
    cout << "\n--- ЗАПУСК ТЕСТА " << testNum << " (ЗАДАНИЕ 2, ВАРИАНТ 2) ---" << endl;
    switch (testNum) {
    case 1:
        // Партия: 100 шт., срок 5 дней.
        // Действия: день1, продажа 10, день2, списание 5, день3, продажа 20, день4, продажа 80 (ошибка)
        batch.newDay();   // день1
        batch.sell(10);
        batch.newDay();   // день2
        batch.writeOff(5);
        batch.newDay();   // день3
        batch.sell(20);
        batch.newDay();   // день4
        batch.sell(80);   // должно выдать ошибку (остаток 65)
        break;
    case 2:
        // Партия: 50 шт., срок 2 дня.
        // Действия: продажа 30, новый день, продажа 1, списание 2, новый день, продажа 10 (ошибка просрочки)
        batch.sell(30);
        batch.newDay();   // день1
        batch.sell(1);
        batch.writeOff(2);
        batch.newDay();   // день2 (срок истекает)
        batch.sell(10);   // ошибка – срок истёк
        break;
    case 3:
        // Партия: 200 шт., срок 3 дня.
        // Действия: новый день, продажа 150, новый день, списание 30, новый день, продажа 20
        batch.newDay();
        batch.sell(150);
        batch.newDay();
        batch.writeOff(30);
        batch.newDay();
        batch.sell(20);
        break;
    default:
        cout << "Неверный номер теста!" << endl;
        return;
    }
    batch.printRemaining();
    batch.printFullReport();
}

// =============== ТЕСТЫ ДЛЯ ЗАДАНИЯ 3 (ОШИБКИ) ===============
void testErrors() {
    cout << "\n========== ТЕСТИРОВАНИЕ ОШИБОЧНЫХ СИТУАЦИЙ (ЗАДАНИЕ 3) ==========" << endl;

    // 1. Отрицательное начальное количество
    cout << "\n--- Тест 1: отрицательное начальное количество ---" << endl;
    ValidatedExpiringGoodsBatch batch1(-10, "Отрицательный товар", 1, 1, 2024, 10);
    batch1.printRemaining();

    // 2. Отрицательный срок годности
    cout << "\n--- Тест 2: отрицательный срок годности ---" << endl;
    ValidatedExpiringGoodsBatch batch2(100, "Плохой срок", 1, 1, 2024, -5);
    batch2.printRemaining();

    // 3. Продажа отрицательного количества
    cout << "\n--- Тест 3: продажа отрицательного количества ---" << endl;
    ValidatedExpiringGoodsBatch batch3(100, "Тест", 1, 1, 2024, 10);
    batch3.sell(-5);

    // 4. Списание отрицательного количества
    cout << "\n--- Тест 4: списание отрицательного количества ---" << endl;
    ValidatedExpiringGoodsBatch batch4(100, "Тест", 1, 1, 2024, 10);
    batch4.writeOff(-3);

    // 5. Продажа большего количества, чем есть
    cout << "\n--- Тест 5: продажа больше остатка ---" << endl;
    ValidatedExpiringGoodsBatch batch5(50, "Тест", 1, 1, 2024, 10);
    batch5.sell(100);

    // 6. Списание большего количества, чем есть
    cout << "\n--- Тест 6: списание больше остатка ---" << endl;
    ValidatedExpiringGoodsBatch batch6(30, "Тест", 1, 1, 2024, 10);
    batch6.writeOff(40);

    // 7. Продажа после истечения срока годности
    cout << "\n--- Тест 7: продажа просроченного товара ---" << endl;
    ValidatedExpiringGoodsBatch batch7(100, "Просрочка", 1, 1, 2024, 1);
    batch7.newDay();   // срок стал 0
    batch7.newDay();   // срок -1 (но у нас проверка останавливает на 0)
    batch7.sell(10);
}

// =============== ОСНОВНАЯ ПРОГРАММА ===============
int main() {
    setlocale(LC_ALL, "Russian");
    cout << "Практическое задание к теме 3\n";
    cout << "Выберите режим:\n";
    cout << "1 - Задание 1 (тестовые сценарии для базового класса)\n";
    cout << "2 - Задание 2 (интерактивная работа с классом-наследником)\n";
    cout << "3 - Задание 3 (демонстрация обработки ошибок)\n";
    cout << "Ваш выбор: ";
    int mode;
    cin >> mode;
    cin.ignore(numeric_limits<streamsize>::max(), '\n');

    if (mode == 1) {
        // ЗАДАНИЕ 1: ввод данных и выбор теста
        string name;
        int qty, d, m, y;
        cout << "Введите наименование товара: ";
        getline(cin, name);
        cout << "Введите количество товара (шт.): ";
        cin >> qty;
        cout << "Введите дату поставки (день месяц год): ";
        cin >> d >> m >> y;

        GoodsBatch batch(qty, name, d, m, y);
        cout << "\nВыберите тест (1-3): ";
        int testNum;
        cin >> testNum;
        runTest1(batch, testNum);
    }
    else if (mode == 2) {
        // ЗАДАНИЕ 2: интерактивное меню с классом-наследником
        string name;
        int qty, d, m, y, shelfLife;
        cout << "Введите наименование товара: ";
        cin.ignore();
        getline(cin, name);
        cout << "Введите количество товара (шт.): ";
        cin >> qty;
        cout << "Введите дату поставки (день месяц год): ";
        cin >> d >> m >> y;
        cout << "Введите срок годности (дней): ";
        cin >> shelfLife;

        ExpiringGoodsBatch batch(qty, name, d, m, y, shelfLife);
        int choice;
        do {
            cout << "\n=== МЕНЮ ДЕЙСТВИЙ ===" << endl;
            cout << "1. Продажа (1 шт. по умолчанию)" << endl;
            cout << "2. Продажа (произвольное количество)" << endl;
            cout << "3. Списание (1 шт. по умолчанию)" << endl;
            cout << "4. Списание (произвольное количество)" << endl;
            cout << "5. Новый день!" << endl;
            cout << "6. Вывести остаток" << endl;
            cout << "7. Полный отчёт" << endl;
            cout << "0. Выход" << endl;
            cout << "Ваш выбор: ";
            cin >> choice;

            switch (choice) {
            case 1: batch.sell(); break;
            case 2: {
                int q;
                cout << "Введите количество для продажи: ";
                cin >> q;
                batch.sell(q);
                break;
            }
            case 3: batch.writeOff(); break;
            case 4: {
                int q;
                cout << "Введите количество для списания: ";
                cin >> q;
                batch.writeOff(q);
                break;
            }
            case 5: batch.newDay(); break;
            case 6: batch.printRemaining(); break;
            case 7: batch.printFullReport(); break;
            case 0: cout << "Выход из программы." << endl; break;
            default: cout << "Неверный выбор!" << endl;
            }
        } while (choice != 0);
    }
    else if (mode == 3) {
        testErrors();
    }
    else {
        cout << "Неверный режим!" << endl;
    }

    return 0;
}