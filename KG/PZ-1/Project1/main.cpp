#include <iostream>
#include <cmath>

int main() {
    double a, b, x;

    std::cout << "Enter first number: ";
    std::cin >> a;
    std::cout << "Enter second number: ";
    std::cin >> b;

    // Choose the larger number
    if (a >= b)
        x = a;
    else
        x = b;

    // Calculate F(x) = -sin(x - 5)
    double result = -sin(x - 5);

    // Output the result
    std::cout << "Larger number: " << x << std::endl;
    std::cout << "F(x) = -sin(x - 5) = " << result << std::endl;

    return 0;
}