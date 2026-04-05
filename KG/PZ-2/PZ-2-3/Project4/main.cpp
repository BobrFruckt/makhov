#include <iostream>
#include <cmath>

double recursiveSum(double total = 0) {
    double x;
    std::cout << "Enter a number: ";
    std::cin >> x;
    double result = -sin(x - 5);
    std::cout << "F(x) = -sin(x-5) = " << result << std::endl;
    total += result;
    int again;
    std::cout << "Continue? (1-yes, 0-no): ";
    std::cin >> again;
    if (again == 1)
        return recursiveSum(total);
    else
        return total;
}

int main() {
    double sum = recursiveSum();
    std::cout << "Sum of all results = " << sum << std::endl;
    return 0;
}