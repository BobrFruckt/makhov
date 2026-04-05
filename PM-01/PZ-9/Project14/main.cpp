#include <iostream>
#include <fstream>
#include <string>

using namespace std;

int main() {
    setlocale(LC_ALL, "Russian");

    int choice;
    do {
        cout << "\n===== Меню =====" << endl;
        cout << "1. Ввести ФИО и добавить в файлы" << endl;
        cout << "0. Выход" << endl;
        cout << "Ваш выбор: ";
        cin >> choice;
        cin.ignore(); // очистка буфера после ввода числа

        if (choice == 1) {
            string fio;
            cout << "Введите ФИО: ";
            getline(cin, fio);

            // 1. Записываем ФИО в файл 1 (перезапись)
            ofstream file1("file1.txt");
            if (!file1.is_open()) {
                cerr << "Ошибка открытия file1.txt" << endl;
                continue;
            }
            file1 << fio << endl;
            file1.close();
            cout << "ФИО записано в file1.txt (перезапись)" << endl;

            // 2. Считываем данные из файла 1
            ifstream readFile1("file1.txt");
            if (!readFile1.is_open()) {
                cerr << "Ошибка чтения file1.txt" << endl;
                continue;
            }
            string content;
            getline(readFile1, content);
            readFile1.close();

            // 3. Дописываем эти данные в файл 2
            ofstream file2("file2.txt", ios::app); // ios::app – дозапись
            if (!file2.is_open()) {
                cerr << "Ошибка открытия file2.txt" << endl;
                continue;
            }
            file2 << content << endl;
            file2.close();
            cout << "Данные из file1.txt добавлены в file2.txt" << endl;

            // 4. Выводим содержимое обоих файлов на экран
            cout << "\nСодержимое file1.txt:" << endl;
            ifstream f1("file1.txt");
            string line;
            while (getline(f1, line)) {
                cout << line << endl;
            }
            f1.close();

            cout << "\nСодержимое file2.txt:" << endl;
            ifstream f2("file2.txt");
            while (getline(f2, line)) {
                cout << line << endl;
            }
            f2.close();
        }
    } while (choice != 0);

    return 0;
}