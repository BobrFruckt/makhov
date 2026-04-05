package ru.example;

public class Calculator {
    private double memory = 0.0;

    public double add(double a, double b) { return a + b; }
    public double subtract(double a, double b) { return a - b; }
    public double multiply(double a, double b) { return a * b; }
    public double divide(double a, double b) {
        if (b == 0) throw new ArithmeticException("Деление на ноль!");
        return a / b;
    }
    public double power(double base, double exponent) { return Math.pow(base, exponent); }
    public double squareRoot(double x) {
        if (x < 0) throw new ArithmeticException("Корень из отрицательного числа!");
        return Math.sqrt(x);
    }
    public long factorial(int n) {
        if (n < 0) throw new IllegalArgumentException("Факториал отрицательного числа не определён!");
        long result = 1;
        for (int i = 2; i <= n; i++) result *= i;
        return result;
    }
    public void memorySave(double value) { memory = value; }
    public double memoryRecall() { return memory; }
    public void memoryAdd(double value) { memory += value; }
    public void memoryClear() { memory = 0.0; }
}