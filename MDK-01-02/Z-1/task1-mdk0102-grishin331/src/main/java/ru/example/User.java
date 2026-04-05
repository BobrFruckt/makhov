package ru.example;

public class User {
    private static int nextId = 1;
    private final int id;
    private String name;
    private int age;
    private String gender;

    public User(String name, int age, String gender) {
        this.id = nextId++;
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getGender() { return gender; }

    @Override
    public String toString() {
        return "User{id=" + id + ", name='" + name + "', age=" + age + ", gender='" + gender + "'}";
    }
}