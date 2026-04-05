#include <iostream>
#include <cmath>

using namespace std;

// Математическая функция по варианту 1: F(x) = -sin(x - 5)
double f(double x) {
    return -sin(x - 5);
}

// ---------- Задание 1 ----------
void task1() {
    double x;
    int cont;
    do {
        cout << "Enter x: ";
        cin >> x;
        double result = f(x);
        cout << "F(x) = " << result << endl;
        cout << "Continue? (1 - yes, 0 - no): ";
        cin >> cont;
    } while (cont == 1);
}

// ---------- Задание 2 ----------
bool oneIteration() {
    double x;
    cout << "Enter x: ";
    cin >> x;
    double result = f(x);
    cout << "F(x) = " << result << endl;
    int cont;
    cout << "Continue? (1 - yes, 0 - no): ";
    cin >> cont;
    return cont == 1;
}

void task2() {
    while (oneIteration());
}

// ---------- Задание 3 (рекурсивное) ----------
double recursiveSum(double currentSum = 0.0) {
    double x;
    cout << "Enter x: ";
    cin >> x;
    double result = f(x);
    cout << "F(x) = " << result << endl;
    double newSum = currentSum + result;
    int cont;
    cout << "Continue? (1 - yes, 0 - no): ";
    cin >> cont;
    if (cont == 1) {
        return recursiveSum(newSum);
    }
    else {
        return newSum;
    }
}

void task3() {
    double total = recursiveSum();
    cout << "Sum of all computed values: " << total << endl;
}

int main() {
    // Раскомментировать нужную строку:
    // task1();   // Задание 1
    // task2();   // Задание 2
    task3();      // Задание 3 (необязательное)

    return 0;
}