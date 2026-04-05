#include <iostream>
#include <cmath>

double calculate(double x) {
    return -sin(x - 5);
}

int main() {
    double x;
    int again;
    do {
        std::cout << "Enter a number: ";
        std::cin >> x;
        std::cout << "F(x) = -sin(x-5) = " << calculate(x) << std::endl;
        std::cout << "Continue? (1-yes, 0-no): ";
        std::cin >> again;
    } while (again == 1);
    return 0;
}