#include <iostream>
#include <fstream>
#include <string>
#include <vector>
#include <algorithm>
#include <cctype>

using namespace std;

// ========== ЗАДАНИЕ 1 ==========
void task1() {
    const string inputFilename = "input.txt";
    const string outputFilename = "output.txt";

    // Открываем входной файл
    ifstream inFile(inputFilename);
    if (!inFile.is_open()) {
        cerr << "Ошибка: не удалось открыть файл " << inputFilename << endl;
        return;
    }

    vector<string> words;
    string word;
    int count = 0;
    // Читаем слова (по одному в строке)
    while (getline(inFile, word) && count < 40) {
        if (word.length() > 80) {
            cerr << "Предупреждение: слово \"" << word << "\" превышает 80 символов, будет обрезано." << endl;
            word = word.substr(0, 80);
        }
        words.push_back(word);
        count++;
    }
    inFile.close();

    if (words.empty()) {
        cout << "Файл пуст или не содержит слов." << endl;
        return;
    }

    // Сортируем в алфавитном порядке
    sort(words.begin(), words.end());

    // Записываем в выходной файл
    ofstream outFile(outputFilename);
    if (!outFile.is_open()) {
        cerr << "Ошибка: не удалось создать файл " << outputFilename << endl;
        return;
    }

    for (const auto& w : words) {
        outFile << w << endl;
    }
    outFile.close();

    cout << "Задание 1 выполнено. Слова отсортированы и записаны в " << outputFilename << endl;
}

// ========== ЗАДАНИЕ 2 ==========
void task2() {
    const string filename1 = "primer1.txt";
    const string filename2 = "primer2.txt";

    // 1. Вводим число и сохраняем в primer1.txt
    double number;
    cout << "Введите число: ";
    cin >> number;
    cin.ignore(); // очистка буфера

    ofstream outFile1(filename1);
    if (!outFile1.is_open()) {
        cerr << "Ошибка: не удалось создать файл " << filename1 << endl;
        return;
    }
    outFile1 << number;
    outFile1.close();
    cout << "Число " << number << " записано в " << filename1 << endl;

    // 2. Предлагаем пользователю изменить файл вручную (для проверки ошибки)
    cout << "\nТеперь вы можете вручную изменить файл " << filename1
        << " (добавить строку или текст).\nНажмите Enter, когда закончите...";
    cin.get(); // ждём нажатия Enter

    // 3. Читаем из primer1.txt и проверяем, число ли там
    ifstream inFile1(filename1);
    if (!inFile1.is_open()) {
        cerr << "Ошибка: не удалось открыть файл " << filename1 << endl;
        return;
    }

    string content;
    getline(inFile1, content);
    inFile1.close();

    // Проверяем, является ли содержимое числом (допускаем целые и дробные, с точкой)
    bool isNumber = true;
    bool hasDecimalPoint = false;
    if (content.empty()) {
        isNumber = false;
    }
    else {
        for (size_t i = 0; i < content.length(); ++i) {
            char c = content[i];
            if (i == 0 && c == '-') continue; // знак минус в начале
            if (c == '.') {
                if (hasDecimalPoint) { // вторая точка
                    isNumber = false;
                    break;
                }
                hasDecimalPoint = true;
            }
            else if (!isdigit(c)) {
                isNumber = false;
                break;
            }
        }
    }

    if (!isNumber) {
        cout << "В файле строка. Необходимо число." << endl;
        return;
    }

    // Преобразуем в число
    double readNumber = stod(content);
    double half = readNumber * 0.5;

    // Сохраняем 50% в primer2.txt
    ofstream outFile2(filename2);
    if (!outFile2.is_open()) {
        cerr << "Ошибка: не удалось создать файл " << filename2 << endl;
        return;
    }
    outFile2 << half;
    outFile2.close();

    cout << "50% от числа " << readNumber << " равно " << half
        << ". Результат сохранён в " << filename2 << endl;
}

// ========== ГЛАВНОЕ МЕНЮ ==========
int main() {
    setlocale(LC_ALL, "Russian");

    int choice;
    do {
        cout << "\n===== МЕНЮ =====" << endl;
        cout << "1. Задание 1 (сортировка слов из файла)" << endl;
        cout << "2. Задание 2 (работа с числами и проверка строки)" << endl;
        cout << "0. Выход" << endl;
        cout << "Ваш выбор: ";
        cin >> choice;
        cin.ignore();

        switch (choice) {
        case 1:
            task1();
            break;
        case 2:
            task2();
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