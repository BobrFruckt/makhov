package ru.example;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Users {
    private final List<User> userList = new ArrayList<>();

    public void addUser(String name, int age, String gender) {
        userList.add(new User(name, age, gender));
    }

    public List<User> getAll() {
        return new ArrayList<>(userList);
    }

    public void printAll() {
        userList.forEach(System.out::println);
    }

    // ---- Дополнительные методы (задания 4 и 5) ----
    public List<User> getMales() {
        return userList.stream()
                .filter(u -> "MALE".equalsIgnoreCase(u.getGender()))
                .collect(Collectors.toList());
    }

    public List<User> getFemales() {
        return userList.stream()
                .filter(u -> "FEMALE".equalsIgnoreCase(u.getGender()))
                .collect(Collectors.toList());
    }

    public int count() {
        return userList.size();
    }

    public double averageAge() {
        if (userList.isEmpty()) return 0.0;
        return userList.stream().mapToInt(User::getAge).average().orElse(0.0);
    }
}