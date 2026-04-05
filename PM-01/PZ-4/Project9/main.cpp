#include <iostream>
#include <string>
#include <algorithm> // для sort

using namespace std;

// Задание 1: подсчёт вхождения символа в строку
void task1() {
    string str;
    char ch;
    cout << "Введите строку: ";
    cin.ignore(); // очистка буфера перед getline
    getline(cin, str);
    cout << "Введите символ для поиска: ";
    cin >> ch;

    int count = 0;
    for (char c : str) {
        if (c == ch) count++;
    }

    if (count > 0) {
        cout << "Данный символ встречается в строке " << count << " раз(а)" << endl;
    }
    else {
        cout << "Строка не содержит символ" << endl;
    }
}

// Задание 2: замена символа в строке
void task2() {
    string str;
    char ch1, ch2;
    cout << "Введите строку: ";
    cin.ignore();
    getline(cin, str);
    cout << "Введите символ для поиска: ";
    cin >> ch1;
    cout << "Введите символ для замены: ";
    cin >> ch2;

    bool found = false;
    for (char& c : str) {
        if (c == ch1) {
            c = ch2;
            found = true;
        }
    }

    if (found) {
        cout << "Символ заменен. Новая строка: " << str << endl;
    }
    else {
        cout << "Символ не найден" << endl;
    }
}

// Задание 3: сортировка массива и бинарный поиск
void task3() {
    const int SIZE = 10;
    int arr[SIZE];

    cout << "Введите 10 целых чисел:" << endl;
    for (int i = 0; i < SIZE; i++) {
        cout << "Элемент " << i + 1 << ": ";
        cin >> arr[i];
    }

    // Сортировка по возрастанию
    sort(arr, arr + SIZE);

    cout << "Отсортированный массив: ";
    for (int i = 0; i < SIZE; i++) {
        cout << arr[i] << " ";
    }
    cout << endl;

    int searchNum;
    cout << "Введите число для поиска: ";
    cin >> searchNum;

    // Линейный поиск (можно заменить на бинарный, но для наглядности оставим линейный)
    int pos = -1;
    for (int i = 0; i < SIZE; i++) {
        if (arr[i] == searchNum) {
            pos = i; // позиция (индекс) в отсортированном массиве
            break;
        }
    }

    if (pos != -1) {
        cout << "Число найдено на позиции " << pos + 1 << " (индекс " << pos << ")" << endl;
    }
    else {
        cout << "Число не найдено" << endl;
    }
}

// Главное меню
int main() {
    setlocale(LC_ALL, "Russian"); // для корректного вывода русских символов

    int choice;
    do {
        cout << "\n===== МЕНЮ =====" << endl;
        cout << "1. Задание 1 (поиск символа в строке)" << endl;
        cout << "2. Задание 2 (замена символа в строке)" << endl;
        cout << "3. Задание 3 (сортировка массива и поиск числа)" << endl;
        cout << "0. Выход" << endl;
        cout << "Ваш выбор: ";
        cin >> choice;

        switch (choice) {
        case 1:
            task1();
            break;
        case 2:
            task2();
            break;
        case 3:
            task3();
            break;
        case 0:
            cout << "Выход из программы." << endl;
            break;
        default:
            cout << "Неверный выбор. Попробуйте снова." << endl;
        }
    } while (choice != 0);

    return 0;
}