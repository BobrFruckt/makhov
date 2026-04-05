#include <iostream>
#include <string>

using namespace std;

// ================= ЗАДАНИЕ 1 =================
// Функция меняет местами четные и нечетные ячейки (0<->1, 2<->3, 4<->5)
void swapPairs(int* arr, int size) {
    for (int i = 0; i < size - 1; i += 2) {
        int temp = arr[i];
        arr[i] = arr[i + 1];
        arr[i + 1] = temp;
    }
}

void task1() {
    const int SIZE = 6;
    int* arr = new int[SIZE];

    cout << "Задание 1: заполните массив из 6 целых чисел\n";
    for (int i = 0; i < SIZE; i++) {
        cout << "Введите " << i + 1 << "-й элемент: ";
        cin >> arr[i];
    }

    cout << "Исходный массив: ";
    for (int i = 0; i < SIZE; i++) {
        cout << arr[i] << " ";
    }
    cout << endl;

    swapPairs(arr, SIZE);

    cout << "Изменённый массив (после обмена пар): ";
    for (int i = 0; i < SIZE; i++) {
        cout << arr[i] << " ";
    }
    cout << endl;

    delete[] arr;
}

// ================= ЗАДАНИЕ 2 =================
void decrement(int x) {
    x--;
    cout << "decrement(int x): внутри функции x = " << x << " (передача по значению, оригинал не изменился)" << endl;
}

void decrement(int* x) {
    if (x != nullptr) {
        (*x)--;
        cout << "decrement(int* x): значение по указателю стало " << *x << " (оригинал изменён)" << endl;
    }
}

void task2() {
    cout << "\nЗадание 2: демонстрация декремента\n";
    int a = 10;
    cout << "Исходное a = " << a << endl;
    decrement(a);
    cout << "После decrement(a) значение a = " << a << " (не изменилось)\n";

    decrement(&a);
    cout << "После decrement(&a) значение a = " << a << " (уменьшилось на 1)\n";
}

// ================= ЗАДАНИЕ 3 =================
class IPhone {
private:
    double diagonal;
    double cpuFrequency; // ГГц
public:
    IPhone(double d, double freq) : diagonal(d), cpuFrequency(freq) {}

    string ShowIphone() const {
        return "IPhone: диагональ " + to_string(diagonal) + "\", частота процессора " + to_string(cpuFrequency) + " ГГц";
    }
};

class Xiaomi {
private:
    double diagonal;
    double cpuFrequency;
public:
    Xiaomi(double d, double freq) : diagonal(d), cpuFrequency(freq) {}

    string ShowXiaomi() const {
        return "Xiaomi: диагональ " + to_string(diagonal) + "\", частота процессора " + to_string(cpuFrequency) + " ГГц";
    }
};

void task3() {
    cout << "\nЗадание 3: вызов методов через указатели на функции\n";

    IPhone iphone(6.1, 3.2);
    Xiaomi xiaomi(6.7, 2.8);

    // Указатели на методы классов
    string(IPhone:: * iphoneShow)() const = &IPhone::ShowIphone;
    string(Xiaomi:: * xiaomiShow)() const = &Xiaomi::ShowXiaomi;

    // Вызов через объекты
    cout << (iphone.*iphoneShow)() << endl;
    cout << (xiaomi.*xiaomiShow)() << endl;
}

// ================= MAIN =================
int main() {
    setlocale(LC_ALL, "Russian");

    task1();
    task2();
    task3();

    return 0;
}