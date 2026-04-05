#include <iostream>
#include <cmath>

double calculate(double x) {
    return -sin(x - 5);
}

bool interact() {
    double x;
    std::cout << "Enter a number: ";
    std::cin >> x;
    std::cout << "F(x) = -sin(x-5) = " << calculate(x) << std::endl;
    int again;
    std::cout << "Continue? (1-yes, 0-no): ";
    std::cin >> again;
    return again == 1;
}

int main() {
    while (interact());
    return 0;
}