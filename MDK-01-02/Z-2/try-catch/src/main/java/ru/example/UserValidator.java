package ru.example;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class UserValidator {
    // Разрешены только латинские буквы, цифры и подчёркивание
    private static final Pattern VALID_PATTERN = Pattern.compile("^[a-zA-Z0-9_]+$");

    // Хранилище успешно добавленных пар
    private final List<Credentials> storage = new ArrayList<>();

    /**
     * Метод проверяет логин, пароль и подтверждение.
     * При успехе сохраняет пару в ArrayList.
     * @throws LoginException если логин невалиден
     * @throws PasswordException если пароль невалиден или не совпадает
     */
    public void validateAndSave(String login, String password, String confirmPassword)
            throws LoginException, PasswordException {

        // ----- Проверка логина -----
        if (login == null || login.trim().isEmpty()) {
            throw new LoginException("Логин не может быть пустым.");
        }
        if (login.length() >= 15) {
            throw new LoginException("Логин должен содержать менее 15 символов. (текущая длина: " + login.length() + ")");
        }
        if (!VALID_PATTERN.matcher(login).matches()) {
            throw new LoginException("Логин может содержать только латинские буквы, цифры и знак подчёркивания.");
        }

        // ----- Проверка пароля -----
        if (password == null || password.trim().isEmpty()) {
            throw new PasswordException("Пароль не может быть пустым.");
        }
        if (password.length() < 7 || password.length() > 20) {
            throw new PasswordException("Пароль должен быть длиной от 7 до 20 символов. (текущая длина: " + password.length() + ")");
        }
        if (!VALID_PATTERN.matcher(password).matches()) {
            throw new PasswordException("Пароль может содержать только латинские буквы, цифры и знак подчёркивания.");
        }
        if (!password.equals(confirmPassword)) {
            throw new PasswordException("Пароль и подтверждение не совпадают.");
        }

        // Если всё хорошо – сохраняем
        storage.add(new Credentials(login, password));
        System.out.println("Успешно добавлен пользователь: " + login);
    }

    /** Выводит все сохранённые логины и пароли в консоль */
    public void printAll() {
        if (storage.isEmpty()) {
            System.out.println("Список сохранённых записей пуст.");
            return;
        }
        System.out.println("\n=== Все сохранённые логины и пароли ===");
        for (Credentials cred : storage) {
            System.out.println(cred);
        }
    }

    // Демонстрация работы
    public static void main(String[] args) {
        UserValidator validator = new UserValidator();

        // Пример 1: корректные данные
        System.out.println("--- Попытка 1 (корректные) ---");
        try {
            validator.validateAndSave("ivan_123", "qwerty7", "qwerty7");
        } catch (LoginException | PasswordException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        // Пример 2: ещё корректные
        System.out.println("\n--- Попытка 2 (корректные) ---");
        try {
            validator.validateAndSave("petr_88", "pass_1234", "pass_1234");
        } catch (LoginException | PasswordException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        // Пример 3: логин слишком длинный (>14 символов)
        System.out.println("\n--- Попытка 3 (логин длинный) ---");
        try {
            validator.validateAndSave("very_long_login_exceeds_15", "pass123", "pass123");
        } catch (LoginException | PasswordException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        // Пример 4: пароль короткий (меньше 7)
        System.out.println("\n--- Попытка 4 (пароль короткий) ---");
        try {
            validator.validateAndSave("user1", "123", "123");
        } catch (LoginException | PasswordException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        // Пример 5: недопустимые символы в логине
        System.out.println("\n--- Попытка 5 (недопустимые символы в логине) ---");
        try {
            validator.validateAndSave("ivan@mail", "pass1234", "pass1234");
        } catch (LoginException | PasswordException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        // Пример 6: пароль и подтверждение не совпадают
        System.out.println("\n--- Попытка 6 (пароли не совпадают) ---");
        try {
            validator.validateAndSave("anna", "password123", "password321");
        } catch (LoginException | PasswordException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        // Выводим все успешно сохранённые пары
        validator.printAll();
    }
}